package controller;

import java.io.IOException;

import dao.AccessRequestDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.AccessRequest;

@WebServlet("/RequestAccessServlet")
public class RequestAccessServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        try {

            String fileIdStr =
                    request.getParameter("fileId");

            if (fileIdStr == null ||
                fileIdStr.isEmpty()) {

                response.getWriter()
                        .write("FAILED");

                return;
            }

            int fileId =
                    Integer.parseInt(fileIdStr);

            HttpSession session =
                    request.getSession(false);

            String username = null;
            String userEmail = null;

            if (session != null) {

                username =
                    (String) session.getAttribute(
                        "username"
                    );

                userEmail =
                    (String) session.getAttribute(
                        "email"
                    );
            }

            AccessRequest accessRequest =
                    new AccessRequest();

            accessRequest.setFileId(fileId);

            accessRequest.setUsername(
                    username != null
                    ? username
                    : "Client"
            );

            accessRequest.setUserEmail(
                    userEmail != null
                    ? userEmail
                    : "client@gmail.com"
            );

            accessRequest.setRequestStatus(
                    "Pending"
            );

            AccessRequestDAO dao =
                    new AccessRequestDAO();

            boolean success =
                    dao.saveRequest(
                        accessRequest
                    );

            if (success) {

                response.getWriter()
                        .write("SUCCESS");

            } else {

                response.getWriter()
                        .write("FAILED");
            }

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