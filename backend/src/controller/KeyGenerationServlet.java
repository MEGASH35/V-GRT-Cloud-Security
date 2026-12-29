package controller;

import java.io.IOException;

import dao.KeyDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.SecurityKey;
import util.KeyGenerator;

@WebServlet("/KeyGenerationServlet")
public class KeyGenerationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String fileIdStr = request.getParameter("fileId");

        if (fileIdStr == null || fileIdStr.isEmpty()) {
            response.getWriter().println("File ID is required.");
            return;
        }

        int fileId = Integer.parseInt(fileIdStr);

        // Generate AES key
        String generatedKey = KeyGenerator.generateAESKey();

        SecurityKey securityKey = new SecurityKey();
        securityKey.setFileId(fileId);
        securityKey.setSecretKey(generatedKey);

        KeyDAO dao = new KeyDAO();

        if (dao.saveKey(securityKey)) {
            response.getWriter().println("Security key generated successfully.");
        } else {
            response.getWriter().println("Failed to generate security key.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}