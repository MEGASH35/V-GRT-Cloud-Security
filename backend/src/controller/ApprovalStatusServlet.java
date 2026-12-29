package controller;

import java.io.IOException;

import dao.AccessRequestDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ApprovalStatusServlet")
public class ApprovalStatusServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int fileId =
            Integer.parseInt(
                request.getParameter("fileId"));

        AccessRequestDAO dao =
            new AccessRequestDAO();

        if (dao.isApproved(fileId)) {

            response.getWriter()
                    .write("APPROVED");

        } else {

            response.getWriter()
                    .write("PENDING");
        }
    }
}