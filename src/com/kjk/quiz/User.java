package com.kjk.quiz;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;

public class User {
    // Overloaded login for GUI
    public static boolean login(String uname, String pass) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, uname);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Overloaded register for GUI
    public static boolean register(String uname, String pass) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO users(username, password) VALUES(?, ?)");
            ps.setString(1, uname);
            ps.setString(2, pass);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    private String username;
    private String password;
    private String role;

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public static User login(Scanner sc) {
        System.out.print("Enter username: ");
        String uname = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, uname);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("✅ Login successful as " + rs.getString("role") + "!");
                return new User(uname, pass, rs.getString("role"));
            } else {
                System.out.println("❌ Invalid credentials.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void register(Scanner sc) {
        System.out.print("Enter new username: ");
        String uname = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO users(username, password) VALUES(?, ?)");
            ps.setString(1, uname);
            ps.setString(2, pass);
            ps.executeUpdate();
            System.out.println("✅ Registered successfully! You can now log in.");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("⚠️ Username already exists!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getRole() { return role; }
    public String getUsername() { return username; }
}
