package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AuthorDashboard")
public class AuthorDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null
                || session.getAttribute("user") == null) {

            System.out.println(
                    "AuthorDashboard: No valid session");

            response.sendRedirect(
                    request.getContextPath()
                    + "/login.html");

            return;
        }

        System.out.println(
                "AuthorDashboard: Session Valid");

        request.getRequestDispatcher(
                "/author-dashboard.html")
                .forward(request, response);
    }
}