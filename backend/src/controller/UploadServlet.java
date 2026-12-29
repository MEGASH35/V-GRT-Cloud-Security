
package controller;

import java.io.IOException;
import java.io.InputStream;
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
import util.CloudinaryService;

@WebServlet("/UploadServlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 1024L * 1024 * 50,
    maxRequestSize = 1024L * 1024 * 55
)
public class UploadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String uploadedPublicId = null;

        try {
            HttpSession session = request.getSession(false);

            if (session == null) {
                response.sendRedirect(
                    request.getContextPath() + "/login.html"
                );
                return;
            }

            String owner = (String) session.getAttribute("username");

            if (owner == null || owner.trim().isEmpty()) {
                response.sendRedirect(
                    request.getContextPath() + "/login.html"
                );
                return;
            }

            Part filePart = request.getPart("file");

            if (filePart == null || filePart.getSize() == 0
                    || filePart.getSubmittedFileName() == null
                    || filePart.getSubmittedFileName().trim().isEmpty()) {

                response.sendRedirect(
                    request.getContextPath() + "/upload.html?status=nofile"
                );
                return;
            }

            // Safely extract original filename
            String submittedName =
                filePart.getSubmittedFileName().replace('\\', '/');

            String originalFileName =
                submittedName.substring(submittedName.lastIndexOf('/') + 1);

            if (originalFileName.trim().isEmpty()) {
                response.sendRedirect(
                    request.getContextPath() + "/upload.html?status=nofile"
                );
                return;
            }

            // Generate unique filename
            String extension = "";
            int dot = originalFileName.lastIndexOf('.');

            if (dot > 0) {
                extension = originalFileName.substring(dot);
            }

            String uniqueFileName =
                UUID.randomUUID().toString() + extension;

            // Read file
            byte[] fileData;

            try (InputStream input = filePart.getInputStream()) {
                fileData = input.readAllBytes();
            }

            // Upload to Cloudinary
            uploadedPublicId =
                CloudinaryService.upload(fileData, uniqueFileName);

            // Save file information in TiDB
            FileInfo file = new FileInfo();

            file.setFileName(uniqueFileName);
            file.setOriginalName(originalFileName);
            file.setFilePath(uploadedPublicId);
            file.setFileType(filePart.getContentType());
            file.setFileSize(filePart.getSize());
            file.setOwner(owner);

            boolean saved = new FileDAO().saveFile(file);

            if (!saved) {
                CloudinaryService.delete(uploadedPublicId);
                uploadedPublicId = null;

                response.sendRedirect(
                    request.getContextPath() + "/upload.html?status=failed"
                );
                return;
            }

            response.sendRedirect(
                request.getContextPath() + "/upload.html?status=success"
            );

        } catch (Exception e) {

            e.printStackTrace();

            if (uploadedPublicId != null) {
                try {
                    CloudinaryService.delete(uploadedPublicId);
                } catch (Exception deleteError) {
                    deleteError.printStackTrace();
                }
            }

            response.sendRedirect(
                request.getContextPath() + "/upload.html?status=failed"
            );
        }
    }
}
