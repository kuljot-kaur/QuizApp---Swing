package com.kjk.quiz;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Leaderboard {
    public static java.util.List<String> getTopScores() {
        java.util.List<String> scores = new java.util.ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT username, MAX(score) as max_score FROM scores GROUP BY username ORDER BY max_score DESC LIMIT 10");
            int rank = 1;
            while (rs.next()) {
                scores.add(rank + ". " + rs.getString("username") + " - " + rs.getInt("max_score"));
                rank++;
            }
        } catch (Exception e) {
            scores.add("Error loading leaderboard");
        }
        return scores;
    }
    
    public static java.util.List<String> getAllScores() {
        java.util.List<String> scores = new java.util.ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT username, score FROM scores ORDER BY score DESC");
            int count = 1;
            while (rs.next()) {
                scores.add(count + ". " + rs.getString("username") + " - " + rs.getInt("score") + " points");
                count++;
            }
            if (scores.isEmpty()) {
                scores.add("No scores available yet.");
            }
        } catch (Exception e) {
            scores.add("Error loading scores: " + e.getMessage());
        }
        return scores;
    }
    
    public static void clearAllScores() {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            st.executeUpdate("DELETE FROM scores");
            System.out.println("🗑️ All scores cleared successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
