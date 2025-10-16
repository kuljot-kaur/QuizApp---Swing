package com.kjk.quiz;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 🎓 Java Quiz Platform ===");
            System.out.println("1. User Login / Register");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> {
                    while (true) {
                        System.out.println("\n1) Login\n2) Register\n3) Back");
                        System.out.print("Enter choice: ");
                        int uc = sc.nextInt(); sc.nextLine();
                        if (uc == 1) {
                            User user = User.login(sc);
                            if (user != null) {
                                if ("admin".equalsIgnoreCase(user.getRole())) {
                                    AdminService.adminMenu(sc);
                                } else {
                                    QuizService.userMenu(sc, user);
                                }
                                break;
                            }
                        } else if (uc == 2) {
                            User.register(sc);
                        } else if (uc == 3) {
                            break;
                        } else {
                            System.out.println("Invalid choice!");
                        }
                    }
                }
                case 2 -> AdminService.adminMenu(sc);
                case 3 -> { System.out.println("Goodbye! 👋"); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
