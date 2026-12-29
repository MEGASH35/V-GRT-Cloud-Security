package controller;

import java.io.IOException;

import dao.AccessRequestDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RejectRequestServlet")
public class RejectRequestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    @SuppressWarnings({"CallToPrintStackTrace", "UseSpecificCatch"})
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        try {

            int requestId =
                    Integer.parseInt(
                            request.getParameter("requestId"));

            AccessRequestDAO dao =
                    new AccessRequestDAO();

            boolean success =
                    dao.rejectRequest(requestId);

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