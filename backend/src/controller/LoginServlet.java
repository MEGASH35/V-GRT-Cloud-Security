package controller;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        System.out.println("========== LOGIN ==========");
        System.out.println("Username : " + username);

        UserDAO dao = new UserDAO();

        User user =
                dao.loginUser(
                        username,
                        password);

        if (user == null) {

            System.out.println("LOGIN FAILED");

            response.sendRedirect(
                    request.getContextPath()
                    + "/login.html?error=InvalidUsernameOrPassword");

            return;
        }

        HttpSession session =
                request.getSession(true);

        session.setAttribute("user", user);
session.setAttribute("username", user.getName());
session.setAttribute("email", user.getEmail());
        String role =
                user.getRole()
                    .trim()
                    .toLowerCase();

        System.out.println("LOGIN SUCCESS");
        System.out.println("ROLE : " + role);

        switch (role) {

            case "client" ->
                response.sendRedirect(
                        request.getContextPath()
                        + "/client-dashboard.html");

            case "author" ->
                response.sendRedirect(
                        request.getContextPath()
                        + "/author-dashboard.html");

            case "admin" ->
                response.sendRedirect(
                        request.getContextPath()
                        + "/admin-dashboard.html");

            default ->
                response.sendRedirect(
                        request.getContextPath()
                        + "/login.html?error=InvalidRole");
        }
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(
                request.getContextPath()
                + "/login.html");
    }
}