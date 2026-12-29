package controller;

import dao.FeedbackDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Feedback;

import java.io.IOException;

@WebServlet("/FeedbackServlet")
public class FeedbackServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String message = request.getParameter("message");
        String rating = request.getParameter("rating");

        Feedback feedback = new Feedback();
        feedback.setUsername(username);
        feedback.setEmail(email);
        feedback.setMessage(message);
        feedback.setRating(rating);

        FeedbackDAO dao = new FeedbackDAO();

        if (dao.saveFeedback(feedback)) {
            response.sendRedirect("feedback-success.jsp");
        } else {
            response.getWriter().println("Failed to submit feedback.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("feedback.jsp");
    }
}