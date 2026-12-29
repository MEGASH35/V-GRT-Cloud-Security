package controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import util.DBConnection;

@WebServlet("/DownloadServlet")
public class DownloadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    @SuppressWarnings({"CallToPrintStackTrace", "UseSpecificCatch"})
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam == null || idParam.trim().isEmpty()) {

            response.getWriter().write("Invalid File ID");
            return;
        }

        try {

            int fileId = Integer.parseInt(idParam);

            String sql =
                "SELECT original_name, file_path " +
                "FROM files WHERE id=?";

            try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
            ) {

                ps.setInt(1, fileId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {

                        response.getWriter()
                                .write("File Not Found In Database");
                        return;
                    }

                    String originalName =
                            rs.getString("original_name");

                    String filePath =
                            rs.getString("file_path");

                    System.out.println(
                            "Original Name = " +
                            originalName);

                    System.out.println(
                            "File Path = " +
                            filePath);

                    File file =
                            new File(filePath);

                    System.out.println(
                            "Absolute Path = " +
                            file.getAbsolutePath());

                    System.out.println(
                            "Exists = " +
                            file.exists());

                    if (!file.exists()) {

                        response.getWriter()
                                .write(
                                    "File Not Found On Server"
                                );
                        return;
                    }

                    response.reset();

                    response.setContentType(
                            "application/octet-stream");

                    response.setContentLengthLong(
                            file.length());

                    response.setHeader(
                            "Content-Disposition",
                            "attachment; filename=\"" +
                            originalName + "\""
                    );

                    try (
                        FileInputStream fis =
                            new FileInputStream(file)
                    ) {

                        byte[] buffer =
                                new byte[4096];

                        int bytesRead;

                        while ((bytesRead =
                                fis.read(buffer)) != -1) {

                            response.getOutputStream()
                                    .write(
                                            buffer,
                                            0,
                                            bytesRead
                                    );
                        }

                        response.getOutputStream()
                                .flush();
                    }
                }
            }

        } catch (NumberFormatException e) {

            response.getWriter()
                    .write("Invalid File ID");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter()
                    .write(
                            "Download Failed : " +
                            e.getMessage()
                    );
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}