package controller;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import dao.FileDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import model.FileInfo;

@WebServlet("/UploadServlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 1024 * 1024 * 50,
    maxRequestSize = 1024 * 1024 * 100
)
public class UploadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String UPLOAD_DIR = "uploads";

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            HttpSession session =
                    request.getSession(false);

            if (session == null) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/login.html");

                return;
            }

            Part filePart =
                    request.getPart("file");

            if (filePart == null
                    || filePart.getSubmittedFileName() == null
                    || filePart.getSubmittedFileName().isEmpty()) {

                response.getWriter()
                        .println("No file selected");

                return;
            }

            String uploadPath =
                    getServletContext().getRealPath("")
                    + File.separator
                    + UPLOAD_DIR;

            File uploadDir =
                    new File(uploadPath);

            if (!uploadDir.exists()) {

                uploadDir.mkdirs();
            }

            String originalFileName =
                    new File(
                            filePart.getSubmittedFileName()
                    ).getName();

            String extension = "";

            int dot =
                    originalFileName.lastIndexOf('.');

            if (dot > 0) {

                extension =
                        originalFileName.substring(dot);
            }

            String uniqueFileName =
                    UUID.randomUUID().toString()
                    + extension;

            String filePath =
                    uploadPath
                    + File.separator
                    + uniqueFileName;

            filePart.write(filePath);

            String fileType =
                    filePart.getContentType();

            String owner =
                    (String) session.getAttribute(
                            "username"
                    );

            if (owner == null ||
                owner.trim().isEmpty()) {

                owner = "Unknown";
            }

            FileInfo file =
                    new FileInfo();

            file.setFileName(
                    uniqueFileName);

            file.setOriginalName(
                    originalFileName);

            file.setFilePath(
                    filePath);

            file.setFileType(
                    fileType);

            file.setOwner(
                    owner);

            FileDAO dao =
                    new FileDAO();

            boolean saved =
                    dao.saveFile(file);

            if (saved) {

                System.out.println(
                        "UPLOAD SUCCESS");

                response.sendRedirect(
                        request.getContextPath()
                        + "/upload.html?status=success");

            } else {

                System.out.println(
                        "DATABASE SAVE FAILED");

                response.sendRedirect(
                        request.getContextPath()
                        + "/upload.html?status=failed");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter()
                    .println(
                            "Upload Error : "
                            + e.getMessage());
        }
    }
}