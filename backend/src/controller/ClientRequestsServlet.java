package controller;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;

import dao.AccessRequestDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.AccessRequest;

@WebServlet("/ClientRequestsServlet")
public class ClientRequestsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        AccessRequestDAO dao =
                new AccessRequestDAO();

        List<AccessRequest> requests =
                dao.getAllRequests();

        Gson gson = new Gson();

        response.getWriter().write(
                gson.toJson(requests)
        );
    }
}