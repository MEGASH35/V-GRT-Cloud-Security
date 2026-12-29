package controller;

import java.io.IOException;

import dao.KeyDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/VerifyKeyServlet")
public class VerifyKeyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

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

            String enteredKey =
                request.getParameter("securityKey");

            KeyDAO dao =
                new KeyDAO();

            String actualKey =
                dao.getKeyByFileId(fileId);

            if (actualKey != null &&
                actualKey.equals(enteredKey)) {

                response.getWriter()
                        .write("VALID");

            } else {

                response.getWriter()
                        .write("INVALID");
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