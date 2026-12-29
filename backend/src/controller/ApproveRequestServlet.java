package controller;

import java.io.IOException;

import dao.AccessRequestDAO;
import dao.KeyDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.AccessRequest;
import model.SecurityKey;
import util.KeyGenerator;

@WebServlet("/ApproveRequestServlet")
public class ApproveRequestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        try {

            int requestId =
                    Integer.parseInt(
                            request.getParameter("requestId"));

            AccessRequestDAO requestDAO =
                    new AccessRequestDAO();

            boolean approved =
                    requestDAO.approveRequest(requestId);

            if (!approved) {

                response.getWriter().write("FAILED");
                return;
            }

            AccessRequest accessRequest =
                    requestDAO.getRequestById(requestId);

            if (accessRequest == null) {

                response.getWriter().write("FAILED");
                return;
            }

            int fileId =
                    accessRequest.getFileId();

            String generatedKey =
                    KeyGenerator.generateAESKey();

            SecurityKey securityKey =
                    new SecurityKey();

            securityKey.setFileId(fileId);
            securityKey.setSecretKey(generatedKey);

            KeyDAO keyDAO =
                    new KeyDAO();

            keyDAO.saveKey(securityKey);

            System.out.println(
                    "Key Generated for File ID: "
                    + fileId);

            System.out.println(
                    "Generated Key: "
                    + generatedKey);

            response.getWriter()
                    .write("SUCCESS");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter()
                    .write("ERROR");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}