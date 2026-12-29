package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Feedback;
import util.DBConnection;

public class FeedbackDAO {

    private static final String INSERT_FEEDBACK =
            "INSERT INTO feedback(username,email,message,rating) VALUES(?,?,?,?)";

    public boolean saveFeedback(Feedback feedback) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(INSERT_FEEDBACK)
        ) {

            ps.setString(1, feedback.getUsername());
            ps.setString(2, feedback.getEmail());
            ps.setString(3, feedback.getMessage());
            ps.setString(4, feedback.getRating());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}