
package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dao.KeyDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import util.DBConnection;

@WebServlet("/VerifyKeyServlet")
public class VerifyKeyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null) {
            response.getWriter().write("LOGIN_REQUIRED");
            return;
        }

        String username =
            (String) session.getAttribute("username");

        if (username == null || username.trim().isEmpty()) {
            response.getWriter().write("LOGIN_REQUIRED");
            return;
        }

        try {

            int fileId = Integer.parseInt(
                request.getParameter("fileId")
            );

            String enteredKey =
                request.getParameter("securityKey");

            if (enteredKey == null || enteredKey.trim().isEmpty()) {
                response.getWriter().write("INVALID");
                return;
            }

            // Check that this client has an approved request
            String approvalSql =
                "SELECT id FROM access_requests " +
                "WHERE file_id=? AND username=? " +
                "AND request_status='Approved' LIMIT 1";

            boolean approved = false;

            try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                    con.prepareStatement(approvalSql)
            ) {

                ps.setInt(1, fileId);
                ps.setString(2, username);

                try (ResultSet rs = ps.executeQuery()) {
                    approved = rs.next();
                }
            }

            if (!approved) {
                response.getWriter().write("NOT_APPROVED");
                return;
            }

            // Verify stored security key
            String actualKey =
                new KeyDAO().getKeyByFileId(fileId);

            if (actualKey != null && actualKey.equals(enteredKey)) {

                // Save verified file ID in client session
                session.setAttribute(
                    "verifiedFileId",
                    Integer.valueOf(fileId)
                );

                response.getWriter().write("VALID");

            } else {

                session.removeAttribute("verifiedFileId");

                response.getWriter().write("INVALID");
            }

        } catch (NumberFormatException e) {

            response.getWriter().write("INVALID");

        } catch (Exception e) {

            e.printStackTrace();
            response.getWriter().write("ERROR");
        }
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}
