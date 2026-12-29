package controller;

import java.io.IOException;

import dao.KeyDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/GetSecurityKeyServlet")
public class GetSecurityKeyServlet extends HttpServlet {

    @Override
    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        try {

            int fileId =
                Integer.parseInt(
                    request.getParameter("fileId"));

            KeyDAO dao = new KeyDAO();

            String key =
                dao.getKeyByFileId(fileId);

            if (key != null) {

                response.getWriter().write(key);

            } else {

                response.getWriter().write("-");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().write("-");
        }
    }
}