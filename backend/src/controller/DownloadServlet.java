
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

        HttpSession session =
            request.getSession(false);

        if (session == null) {
            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        String idParam = request.getParameter("id");

        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid File ID"
            );
            return;
        }

        try {

            int fileId = Integer.parseInt(idParam);

            String originalName;
            String publicId;
            String fileType;

            String sql =
                "SELECT original_name, file_path, file_type "
                + "FROM files WHERE id=?";

            try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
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

            if (publicId == null || publicId.trim().isEmpty()
                    || publicId.startsWith("/")) {

                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "This is an old local-storage file. "
                    + "Please upload it again."
                );
                return;
            }

            // Generate signed Cloudinary URL
            String downloadUrl =
                CloudinaryService.getDownloadUrl(publicId);

            HttpURLConnection connection =
                (HttpURLConnection)
                new URL(downloadUrl).openConnection();

            connection.setRequestMethod("GET");
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(60000);

            int status = connection.getResponseCode();

            if (status != HttpURLConnection.HTTP_OK) {

                connection.disconnect();

                response.sendError(
                    HttpServletResponse.SC_BAD_GATEWAY,
                    "Cloudinary file retrieval failed"
                );
                return;
            }

            response.reset();

            response.setContentType(
                fileType != null
                    ? fileType
                    : "application/octet-stream"
            );

            String encodedName =
                URLEncoder.encode(
                    originalName,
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
                InputStream input =
                    connection.getInputStream()
            ) {

                var output = response.getOutputStream();

                byte[] buffer = new byte[8192];

                int bytesRead;

                while ((bytesRead = input.read(buffer)) != -1) {
                    output.write(buffer, 0, bytesRead);
                }

                output.flush();

            } finally {
                connection.disconnect();
            }

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid File ID"
            );

        } catch (Exception e) {

            e.printStackTrace();

            if (!response.isCommitted()) {
                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Download failed"
                );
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
