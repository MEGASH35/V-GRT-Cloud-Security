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

@WebServlet("/CloudFilesServlet")
public class CloudFilesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        StringBuilder json = new StringBuilder();
        json.append("[");

        try (
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM files ORDER BY id DESC"
                    );

            ResultSet rs = ps.executeQuery()
        ) {

            boolean first = true;

            while (rs.next()) {

                if (!first) {
                    json.append(",");
                }

                json.append("{")

                    .append("\"id\":")
                    .append(rs.getInt("id"))
                    .append(",")

                    .append("\"fileName\":\"")
                    .append(rs.getString("file_name"))
                    .append("\",")

                    .append("\"originalName\":\"")
                    .append(rs.getString("original_name"))
                    .append("\",")

                    .append("\"owner\":\"")
                    .append(rs.getString("owner") == null
                            ? ""
                            : rs.getString("owner"))
                    .append("\",")

                    .append("\"filePath\":\"")
                    .append(rs.getString("file_path") == null
                            ? ""
                            : rs.getString("file_path")
                                  .replace("\\", "\\\\"))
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
}