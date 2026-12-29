package controller;

import java.io.IOException;

import dao.KeyDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewKeyServlet")
public class ViewKeyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final KeyDAO keyDAO = new KeyDAO();

    @Override
    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String fileIdStr = request.getParameter("fileId");

        if (fileIdStr == null || fileIdStr.trim().isEmpty()) {
            response.getWriter().println("Invalid File ID");
            return;
        }

        try {

            int fileId = Integer.parseInt(fileIdStr);

            String securityKey = keyDAO.getKeyByFileId(fileId);

            response.setContentType("text/plain");

            if (securityKey != null) {
                response.getWriter().print(securityKey);
            } else {
                response.getWriter().print("No Key Found");
            }

        } catch (NumberFormatException e) {

            response.getWriter().println("Invalid File ID");

        } catch (Exception e) {

            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());

        }
    }
}