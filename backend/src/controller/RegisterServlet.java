package controller;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

   @Override
protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String password = request.getParameter("password");
    String role = request.getParameter("role");

    System.out.println("===== REGISTER =====");
    System.out.println("Name : " + name);
    System.out.println("Email : " + email);
    System.out.println("Password : " + password);
    System.out.println("Role : " + role);

    User user = new User();
    user.setName(name);
    user.setEmail(email);
    user.setPassword(password);
    user.setRole(role);

    UserDAO dao = new UserDAO();

    boolean result = dao.registerUser(user);

    System.out.println("Register Result = " + result);

    if(result){

        System.out.println("REGISTRATION SUCCESS");

        response.sendRedirect(
                request.getContextPath()
                + "/login.html?success=1");

    } else {

        System.out.println("REGISTRATION FAILED");

        response.sendRedirect(
                request.getContextPath()
                + "/register.html?error=1");
    }
}
}