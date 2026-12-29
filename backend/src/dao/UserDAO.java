package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;

public class UserDAO {

    @SuppressWarnings("CallToPrintStackTrace")
    public User loginUser(String username, String password) {

        User user = null;

        String sql =
            "SELECT * FROM users " +
            "WHERE (name=? OR email=? OR author_id=?) " +
            "AND password=?";

        try (
            Connection con =
                DBConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, username);
            ps.setString(3, username);
            ps.setString(4, password);

            System.out.println(
                "Checking Login for : "
                + username
            );

            ResultSet rs =
                ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setId(
                    rs.getInt("id")
                );

                user.setName(
                    rs.getString("name")
                );

                user.setEmail(
                    rs.getString("email")
                );

                user.setPassword(
                    rs.getString("password")
                );

                user.setRole(
                    rs.getString("role")
                );

                System.out.println(
                    "USER FOUND"
                );

            } else {

                System.out.println(
                    "USER NOT FOUND"
                );
            }

        } catch (Exception e) {

            System.out.println(
                "DATABASE ERROR"
            );

            e.printStackTrace();
        }

        return user;
    }

    @SuppressWarnings("CallToPrintStackTrace")
  public boolean registerUser(User user) {

    String sql =
        "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setString(1, user.getName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());
        ps.setString(4, user.getRole());

        int rows = ps.executeUpdate();

        System.out.println("Rows Inserted = " + rows);

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();
    }

    return false;
}
}