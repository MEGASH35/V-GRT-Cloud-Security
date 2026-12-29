
package controller;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dao.KeyDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import util.CloudinaryService;
import util.DBConnection;

@WebServlet("/DownloadServlet")
public class DownloadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // 1. Check login
        if (session == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        String username =
            (String) session.getAttribute("username");

        if (username == null || username.trim().isEmpty()) {
            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        // 2. Validate file ID
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid File ID"
            );
            return;
        }

        HttpURLConnection connection = null;

        try {

            int fileId = Integer.parseInt(idParam);

            String originalName;
            String publicId;
            String fileType;

            // 3. Get file details from TiDB
            String fileSql =
                "SELECT original_name, file_path, file_type " +
                "FROM files WHERE id=?";

            try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(fileSql)
            ) {

                ps.setInt(1, fileId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        response.sendError(
                            HttpServletResponse.SC_NOT_FOUND,
                            "File not found in database"
                        );
                        return;
                    }

                    originalName =
                        rs.getString("original_name");

                    publicId =
                        rs.getString("file_path");

                    fileType =
                        rs.getString("file_type");
                }
            }

            // 4. Check whether the file has an approved request
            String approvalSql =
                "SELECT id FROM access_requests " +
                "WHERE file_id=? AND username=? " +
                "AND request_status='Approved' " +
                "LIMIT 1";

            boolean approved = false;

            try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(approvalSql)
            ) {

                ps.setInt(1, fileId);
                ps.setString(2, username);

                try (ResultSet rs = ps.executeQuery()) {
                    approved = rs.next();
                }
            }

            if (!approved) {
                response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Access request has not been approved"
                );
                return;
            }

            // 5. Check successful security-key verification
            Object verifiedFile =
                session.getAttribute("verifiedFileId");

            if (!(verifiedFile instanceof Integer)
                    || ((Integer) verifiedFile) != fileId) {

                response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Please verify your security key first"
                );
                return;
            }

            // 6. Confirm a security key exists
            String storedKey =
                new KeyDAO().getKeyByFileId(fileId);

            if (storedKey == null || storedKey.trim().isEmpty()) {
                response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Security key not found"
                );
                return;
            }

            // 7. Check Cloudinary public ID
            if (publicId == null
                    || publicId.trim().isEmpty()
                    || publicId.startsWith("/")) {

                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Old local-storage file. Please upload it again."
                );
                return;
            }

            // 8. Generate signed Cloudinary download URL
            String downloadUrl =
                CloudinaryService.getDownloadUrl(publicId);

            getServletContext().log(
                "Starting Cloudinary download for file ID: " + fileId
            );

            connection =
                (HttpURLConnection)
                new URL(downloadUrl).openConnection();

            connection.setRequestMethod("GET");
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(60000);

            int status = connection.getResponseCode();

            // 9. Log actual Cloudinary errors
            if (status != HttpURLConnection.HTTP_OK) {

                String errorMessage = "";

                try (InputStream errorStream =
                        connection.getErrorStream()) {

                    if (errorStream != null) {
                        errorMessage = new String(
                            errorStream.readAllBytes(),
                            StandardCharsets.UTF_8
                        );
                    }
                }

                getServletContext().log(
                    "Cloudinary HTTP Status: " + status
                    + " | Response: " + errorMessage
                );

                response.sendError(
                    HttpServletResponse.SC_BAD_GATEWAY,
                    "Cloudinary retrieval failed. HTTP status: "
                    + status
                );

                return;
            }

            // 10. Send file to client
            response.reset();

            response.setContentType(
                fileType != null
                    ? fileType
                    : "application/octet-stream"
            );

            String encodedName =
                URLEncoder.encode(
                    originalName != null
                        ? originalName
                        : "download",
                    StandardCharsets.UTF_8
                ).replace("+", "%20");

            response.setHeader(
                "Content-Disposition",
                "attachment; filename*=UTF-8''" + encodedName
            );

            long contentLength =
                connection.getContentLengthLong();

            if (contentLength >= 0) {
                response.setContentLengthLong(contentLength);
            }

            try (
                InputStream input = connection.getInputStream()
            ) {

                var output = response.getOutputStream();

                byte[] buffer = new byte[8192];

                int bytesRead;

                while ((bytesRead = input.read(buffer)) != -1) {
                    output.write(buffer, 0, bytesRead);
                }

                output.flush();

            }

            getServletContext().log(
                "File downloaded successfully. File ID: " + fileId
            );

            // Clear verification after download
            session.removeAttribute("verifiedFileId");

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid File ID"
            );

        } catch (Exception e) {

            getServletContext().log(
                "Download error: " + e.getMessage(),
                e
            );

            if (!response.isCommitted()) {
                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Download failed. Check Render logs."
                );
            }

        } finally {

            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
