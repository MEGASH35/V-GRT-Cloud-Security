package controller;

import java.io.IOException;

import dao.AccessRequestDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteRequestServlet")
public class DeleteRequestServlet extends HttpServlet {

    @Override
    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        try {

            int fileId =
                Integer.parseInt(
                    request.getParameter("fileId"));

            AccessRequestDAO dao =
                new AccessRequestDAO();

            boolean success =
                dao.deleteRequestByFileId(fileId);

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
}