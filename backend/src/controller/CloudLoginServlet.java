package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CloudLoginServlet")
public class CloudLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        // Change these credentials as needed
       if ("cloudadmin".equals(username)
        && "cloud123".equals(password)) {

    HttpSession session =
            request.getSession();

    session.setAttribute(
            "cloudProvider",
            username);

    response.sendRedirect(
            "cloud-dashboard.html");
} else {

           response.sendRedirect(
        "cloud-login.html");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}