package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AuthorSessionServlet")
public class AuthorSessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        response.setContentType("application/json");

        if(session != null &&
           "author".equalsIgnoreCase(
               (String)session.getAttribute("role"))) {

            String name =
                (String)session.getAttribute("userName");

            response.getWriter().write(
                "{\"status\":\"success\",\"name\":\""
                + name + "\"}"
            );

        } else {

            response.getWriter().write(
                "{\"status\":\"failed\"}"
            );
        }
    }
}