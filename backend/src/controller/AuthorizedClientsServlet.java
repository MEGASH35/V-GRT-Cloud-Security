package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import util.DBConnection;

@WebServlet("/AuthorizedClientsServlet")
public class AuthorizedClientsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    @SuppressWarnings("CallToPrintStackTrace")
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");

        PrintWriter out = response.getWriter();

        StringBuilder json = new StringBuilder();

        json.append("[");

        try (
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(
                    "SELECT username, user_email, file_id, request_status " +
                    "FROM access_requests " +
                    "WHERE request_status='Approved'"
                );

            ResultSet rs = ps.executeQuery()
        ) {

            boolean first = true;

            while (rs.next()) {

                if (!first) {
                    json.append(",");
                }

                json.append("{")
                    .append("\"username\":\"")
                    .append(rs.getString("username"))
                    .append("\",")

                    .append("\"userEmail\":\"")
                    .append(rs.getString("user_email"))
                    .append("\",")

                    .append("\"fileId\":")
                    .append(rs.getInt("file_id"))
                    .append(",")

                    .append("\"status\":\"")
                    .append(rs.getString("request_status"))
                    .append("\"")
                    .append("}");

                first = false;
            }

            json.append("]");

            out.print(json.toString());

        } catch (Exception e) {

            e.printStackTrace();

            out.print("[]");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}