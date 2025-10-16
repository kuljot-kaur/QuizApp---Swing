package com.kjk.quiz;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizService {

    public static void userMenu(Scanner sc, User user) {
        while (true) {
            System.out.println("\n=== Welcome, " + user.getUsername() + " ===");
            System.out.println("1. Start Quiz");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> startQuiz(sc, user);
                case 2 -> {
                    // Leaderboard.show(); // Console output removed, now handled by GUI
                }
                case 3 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void startQuiz(Scanner sc, User user) {
        int QUESTION_COUNT = 10;
        List<Question> questions = getRandomQuestions(QUESTION_COUNT); // 10 unique questions per quiz
        int score = 0;
        int timePerQuestion = 20; // seconds

        System.out.println("\n🧠 Quiz Started! You have " + timePerQuestion + "s per question.\n");

        for (Question q : questions) {
            System.out.println("\n" + q.getQuestion());
            System.out.println("A) " + q.getOptionA());
            System.out.println("B) " + q.getOptionB());
            System.out.println("C) " + q.getOptionC());
            System.out.println("D) " + q.getOptionD());
            System.out.print("Your answer: ");

            long start = System.currentTimeMillis();
            String ans = sc.nextLine().trim().toUpperCase();
            long end = System.currentTimeMillis();

            if ((end - start) / 1000 > timePerQuestion) {
                System.out.println("⏰ Time’s up! Moving to next question.");
                continue;
            }

            if (ans.equals(q.getCorrect() + "")) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + q.getCorrect());
            }
        }

        System.out.println("\n🏁 Quiz Over! Your score: " + score + "/" + questions.size());
        saveScore(user.getUsername(), score);
    }

    public static List<Question> getRandomQuestions(int count) {
        List<Question> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            // This query fetches 'count' unique questions randomly, never repeating
            ResultSet rs = st.executeQuery("SELECT * FROM questions ORDER BY RAND() LIMIT " + count);
            java.util.HashSet<String> seenQuestions = new java.util.HashSet<>();
            while (rs.next()) {
                String qText = rs.getString("question");
                if (!seenQuestions.contains(qText)) {
                    list.add(new Question(
                        qText,
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct").charAt(0)
                    ));
                    seenQuestions.add(qText);
                }
                if (list.size() >= count) break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void saveScore(String username, int score) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO scores(username, score) VALUES(?, ?)");
            ps.setString(1, username);
            ps.setInt(2, score);
            ps.executeUpdate();
            System.out.println("📊 Score saved successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void addQuestion(String question, String optionA, String optionB, String optionC, String optionD, char correct) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO questions(question, option_a, option_b, option_c, option_d, correct) VALUES(?, ?, ?, ?, ?, ?)"
            );
            ps.setString(1, question);
            ps.setString(2, optionA);
            ps.setString(3, optionB);
            ps.setString(4, optionC);
            ps.setString(5, optionD);
            ps.setString(6, String.valueOf(correct));
            ps.executeUpdate();
            System.out.println("✅ Question added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static java.util.List<String> getAllQuestionsForAdmin() {
        java.util.List<String> questions = new java.util.ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT question, option_a, option_b, option_c, option_d, correct FROM questions");
            while (rs.next()) {
                String questionText = rs.getString("question") + " | " +
                                    rs.getString("option_a") + " | " +
                                    rs.getString("option_b") + " | " +
                                    rs.getString("option_c") + " | " +
                                    rs.getString("option_d") + " | " +
                                    rs.getString("correct");
                questions.add(questionText);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return questions;
    }
    
    public static boolean deleteQuestion(String questionString) {
        String[] parts = questionString.split(" \\| ");
        if (parts.length < 1) return false;
        
        String question = parts[0];
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM questions WHERE question = ?");
            ps.setString(1, question);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean updateQuestion(String originalQuestionString, String newQuestion, 
                                       String newOptionA, String newOptionB, String newOptionC, 
                                       String newOptionD, String newCorrect) {
        String[] parts = originalQuestionString.split(" \\| ");
        if (parts.length < 1) return false;
        
        String originalQuestion = parts[0];
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE questions SET question = ?, option_a = ?, option_b = ?, " +
                "option_c = ?, option_d = ?, correct = ? WHERE question = ?"
            );
            ps.setString(1, newQuestion);
            ps.setString(2, newOptionA);
            ps.setString(3, newOptionB);
            ps.setString(4, newOptionC);
            ps.setString(5, newOptionD);
            ps.setString(6, newCorrect);
            ps.setString(7, originalQuestion);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
