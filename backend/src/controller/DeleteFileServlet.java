package controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import dao.FileDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteFileServlet")
public class DeleteFileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger LOGGER =
            Logger.getLogger(DeleteFileServlet.class.getName());

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam == null || idParam.trim().isEmpty()) {
            response.getWriter().println("Invalid File ID.");
            return;
        }

        try {

            int fileId = Integer.parseInt(idParam);

            FileDAO dao = new FileDAO();

            boolean deleted = dao.deleteFile(fileId);

            if (deleted) {
                response.sendRedirect(
                        "author-dashboard.html?msg=File Deleted Successfully");
            } else {
                response.sendRedirect(
                        "author-dashboard.html?msg=Unable To Delete File");
            }

        } catch (NumberFormatException e) {

            LOGGER.log(Level.WARNING,
                    "Invalid File ID: {0}",
                    idParam);

            response.getWriter().println("Invalid File ID.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}