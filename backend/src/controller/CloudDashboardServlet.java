package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import util.DBConnection;

@WebServlet("/CloudDashboardServlet")
public class CloudDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    @SuppressWarnings({"CallToPrintStackTrace", "UseSpecificCatch", "ConvertToTryWithResources"})
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action =
                request.getParameter("action");

        try {

            Connection con =
                    DBConnection.getConnection();

            if ("fileCount".equals(action)) {

                String sql =
                        "SELECT COUNT(*) FROM files";

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery();

                if (rs.next()) {

                    response.getWriter()
                            .write(
                                String.valueOf(
                                    rs.getInt(1)
                                )
                            );
                }
            }

            else if ("clientCount".equals(action)) {

                String sql =
                        "SELECT COUNT(*) " +
                        "FROM access_requests " +
                        "WHERE request_status='Approved'";

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery();

                if (rs.next()) {

                    response.getWriter()
                            .write(
                                String.valueOf(
                                    rs.getInt(1)
                                )
                            );
                }
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter()
                    .write("0");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}