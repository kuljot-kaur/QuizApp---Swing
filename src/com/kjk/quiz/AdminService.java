package com.kjk.quiz;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class AdminService {

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public static void adminMenu(Scanner sc) {
        System.out.print("Enter admin username: ");
        String uname = sc.nextLine();
        System.out.print("Enter admin password: ");
        String pass = sc.nextLine();

        if (!uname.equals(ADMIN_USERNAME) || !pass.equals(ADMIN_PASSWORD)) {
            System.out.println("❌ Invalid admin credentials!");
            return;
        }

        while (true) {
            System.out.println("\n=== 🛠 Admin Menu ===");
            System.out.println("1. Add Question");
            System.out.println("2. View All Questions");
            System.out.println("3. Delete Question");
            System.out.println("4. Logout");
            int ch = -1;
            while (true) {
                System.out.print("Enter choice: ");
                try {
                    ch = Integer.parseInt(sc.nextLine().trim());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number (1-4).");
                }
            }

            switch (ch) {
                case 1 -> addQuestion(sc);
                case 2 -> viewQuestions();
                case 3 -> deleteQuestion(sc);
                case 4 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addQuestion(Scanner sc) {
        System.out.print("Enter question: ");
        String q = sc.nextLine();
        System.out.print("Option A: ");
        String a = sc.nextLine();
        System.out.print("Option B: ");
        String b = sc.nextLine();
        System.out.print("Option C: ");
        String c = sc.nextLine();
        System.out.print("Option D: ");
        String d = sc.nextLine();
        System.out.print("Correct option (A/B/C/D): ");
        char correct = sc.nextLine().toUpperCase().charAt(0);

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO questions (question, option_a, option_b, option_c, option_d, correct) VALUES (?, ?, ?, ?, ?, ?)"
            );
            ps.setString(1, q);
            ps.setString(2, a);
            ps.setString(3, b);
            ps.setString(4, c);
            ps.setString(5, d);
            ps.setString(6, correct + "");
            ps.executeUpdate();
            System.out.println("✅ Question added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void viewQuestions() {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM questions");
            System.out.println("\n=== 📋 All Questions ===");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " + rs.getString("question") +
                        " [Correct: " + rs.getString("correct") + "]");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void deleteQuestion(Scanner sc) {
        System.out.print("Enter Question ID to delete: ");
        int id = sc.nextInt(); sc.nextLine();
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM questions WHERE id = ?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("🗑 Question deleted successfully!");
            else
                System.out.println("❌ No question found with that ID!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
