
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        // Read database settings from environment variables
        String host = System.getenv("DB_HOST");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (host == null || user == null || password == null) {
            System.out.println("Database settings are missing!");
            return null;
        }

        // TiDB Cloud connection
        String url = "jdbc:mysql://" + host
                + ":4000/cloud_security_db"
                + "?sslMode=VERIFY_IDENTITY";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    url, user, password
            );

            System.out.println("TiDB Cloud Connected Successfully!");

            return con;

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

        }

        return null;
    }
}
