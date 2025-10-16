package com.kjk.quiz;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class QuizAppGUI extends JFrame {
    private void showAdminPanelWithAuth() {
        // Simple admin authentication
        String password = javax.swing.JOptionPane.showInputDialog(this, 
            "Enter admin password:", "Admin Authentication", 
            javax.swing.JOptionPane.QUESTION_MESSAGE);
        
        if (password != null && password.equals("admin123")) {
            cardLayout.show(mainPanel, "admin");
        } else if (password != null) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Invalid password!", "Access Denied", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
    private JButton actionButton;
    private JPanel formFieldsPanel;
    private JPanel mainContentPanel;
    
    private void initLoginPanel() {
        loginPanel = new JPanel(new BorderLayout());
        loginPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        
        // Main content panel
        mainContentPanel = new JPanel();
        mainContentPanel.setLayout(new BoxLayout(mainContentPanel, BoxLayout.Y_AXIS));
        
        // Welcome message
        JLabel welcomeLabel = new JLabel("Welcome to Java QuizApp!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 32));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainContentPanel.add(welcomeLabel);
        mainContentPanel.add(Box.createVerticalStrut(40));
        
        // Login/Register toggle buttons
        JPanel togglePanel = new JPanel();
        JButton loginToggle = new JButton("Login");
        JButton registerToggle = new JButton("Register");
        
        loginToggle.addActionListener(_ -> showLoginForm());
        registerToggle.addActionListener(_ -> showRegisterForm());
        
        togglePanel.add(loginToggle);
        togglePanel.add(Box.createHorizontalStrut(10));
        togglePanel.add(registerToggle);
        
        mainContentPanel.add(togglePanel);
        mainContentPanel.add(Box.createVerticalStrut(20));
        
        // Admin panel button
        JButton adminToggle = new JButton("Admin Panel");
        adminToggle.setAlignmentX(Component.CENTER_ALIGNMENT);
        adminToggle.addActionListener(_ -> showAdminPanelWithAuth());
        mainContentPanel.add(adminToggle);
        mainContentPanel.add(Box.createVerticalStrut(30));
        
        // Form fields panel (initially hidden)
        formFieldsPanel = new JPanel();
        formFieldsPanel.setLayout(new BoxLayout(formFieldsPanel, BoxLayout.Y_AXIS));
        formFieldsPanel.setVisible(false);
        
        // Initialize fields but don't add them yet
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        loginMessageLabel = new JLabel(" ", SwingConstants.CENTER);
        
        mainContentPanel.add(formFieldsPanel);
        
        loginPanel.add(mainContentPanel, BorderLayout.CENTER);
        mainPanel.add(loginPanel, "login");
    }
    
    private void showLoginForm() {
        createFormFields("Login");
        formFieldsPanel.setVisible(true);
        loginPanel.revalidate();
        loginPanel.repaint();
    }
    
    private void showRegisterForm() {
        createFormFields("Register");
        formFieldsPanel.setVisible(true);
        loginPanel.revalidate();
        loginPanel.repaint();
    }
    
    private void createFormFields(String mode) {
        formFieldsPanel.removeAll();
        
        // Form fields
        formFieldsPanel.add(createFormField("Username:", usernameField));
        formFieldsPanel.add(Box.createVerticalStrut(15));
        formFieldsPanel.add(createFormField("Password:", passwordField));
        formFieldsPanel.add(Box.createVerticalStrut(25));
        
        // Action button
        actionButton = new JButton(mode);
        actionButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionButton.addActionListener(_ -> {
            if (actionButton.getText().equals("Login")) {
                handleLogin();
            } else {
                handleRegister();
            }
        });
        formFieldsPanel.add(actionButton);
        formFieldsPanel.add(Box.createVerticalStrut(15));
        
        // Message label
        loginMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formFieldsPanel.add(loginMessageLabel);
        
        clearForm();
    }
    
    private JPanel createFormField(String labelText, JTextField field) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        field.setMaximumSize(field.getPreferredSize());
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        
        return panel;
    }
    

    
    private void clearForm() {
        usernameField.setText("");
        passwordField.setText("");
        loginMessageLabel.setText(" ");
    }
    
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        
        if (username.isEmpty() || password.isEmpty()) {
            loginMessageLabel.setText("Please enter both username and password");
            return;
        }
        
        // Simple authentication (you can enhance this with database check)
        if (username.equals("admin") && password.equals("admin")) {
            loggedInUsername = username;
            loginMessageLabel.setText("Login successful!");
            cardLayout.show(mainPanel, "menu");
        } else {
            // For demo, accept any non-empty credentials
            loggedInUsername = username;
            loginMessageLabel.setText("Login successful!");
            cardLayout.show(mainPanel, "menu");
        }
    }
    
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        
        if (username.isEmpty() || password.isEmpty()) {
            loginMessageLabel.setText("Please enter both username and password");
            return;
        }
        
        // Simple registration (you can enhance this with database storage)
        loggedInUsername = username;
        loginMessageLabel.setText("Registration successful! You are now logged in.");
        cardLayout.show(mainPanel, "menu");
    }

    private void initAdminPanel() {
        adminPanel = new JPanel();
        adminPanel.setLayout(new BoxLayout(adminPanel, BoxLayout.Y_AXIS));
        adminPanel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));
        
        // Title
        JLabel adminLabel = new JLabel("Admin Panel", SwingConstants.CENTER);
        adminLabel.setFont(new Font("Arial", Font.BOLD, 32));
        adminLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        adminPanel.add(adminLabel);
        adminPanel.add(Box.createVerticalStrut(30));
        
        // Admin functions
        JButton viewQuestionsBtn = new JButton("View/Edit Questions");
        viewQuestionsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewQuestionsBtn.addActionListener(_ -> showQuestionsManagement());
        adminPanel.add(viewQuestionsBtn);
        adminPanel.add(Box.createVerticalStrut(15));
        
        JButton addQuestionBtn = new JButton("Add New Question");
        addQuestionBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        addQuestionBtn.addActionListener(_ -> showAddQuestionDialog());
        adminPanel.add(addQuestionBtn);
        adminPanel.add(Box.createVerticalStrut(15));
        
        JButton viewScoresBtn = new JButton("View All Scores");
        viewScoresBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewScoresBtn.addActionListener(_ -> showAllScores());
        adminPanel.add(viewScoresBtn);
        adminPanel.add(Box.createVerticalStrut(15));
        
        JButton deleteScoresBtn = new JButton("Clear All Scores");
        deleteScoresBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        deleteScoresBtn.addActionListener(_ -> clearAllScores());
        adminPanel.add(deleteScoresBtn);
        adminPanel.add(Box.createVerticalStrut(30));
        
        // Back to menu button
        JButton backButton = new JButton("Back to Menu");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));
        adminPanel.add(backButton);
        
        mainPanel.add(adminPanel, "admin");
    }
    
    private void showQuestionsManagement() {
        // Get all questions from database
        java.util.List<String> questions = QuizService.getAllQuestionsForAdmin();
        
        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions found in the database.", 
                "Questions Management", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Create a dialog with a list of questions
        JDialog questionDialog = new JDialog(this, "Manage Questions", true);
        questionDialog.setSize(600, 400);
        questionDialog.setLocationRelativeTo(this);
        
        JPanel dialogPanel = new JPanel(new BorderLayout());
        
        // Create list model and list
        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String question : questions) {
            listModel.addElement(question);
        }
        
        JList<String> questionList = new JList<>(listModel);
        questionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(questionList);
        dialogPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton editBtn = new JButton("Edit Selected");
        editBtn.addActionListener(e -> {
            int selectedIndex = questionList.getSelectedIndex();
            if (selectedIndex != -1) {
                String selectedQuestion = questions.get(selectedIndex);
                editQuestion(selectedQuestion, questionDialog);
            } else {
                JOptionPane.showMessageDialog(questionDialog, "Please select a question to edit.");
            }
        });
        
        JButton deleteBtn = new JButton("Delete Selected");
        deleteBtn.addActionListener(e -> {
            int selectedIndex = questionList.getSelectedIndex();
            if (selectedIndex != -1) {
                int confirm = JOptionPane.showConfirmDialog(questionDialog,
                    "Are you sure you want to delete this question?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String selectedQuestion = questions.get(selectedIndex);
                    if (QuizService.deleteQuestion(selectedQuestion)) {
                        listModel.remove(selectedIndex);
                        questions.remove(selectedIndex);
                        JOptionPane.showMessageDialog(questionDialog, "Question deleted successfully!");
                    } else {
                        JOptionPane.showMessageDialog(questionDialog, "Failed to delete question.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(questionDialog, "Please select a question to delete.");
            }
        });
        
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> questionDialog.dispose());
        
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(closeBtn);
        dialogPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        questionDialog.add(dialogPanel);
        questionDialog.setVisible(true);
    }
    
    private void editQuestion(String originalQuestion, JDialog parentDialog) {
        // Parse the original question to get its components
        String[] parts = originalQuestion.split(" \\| ");
        if (parts.length < 5) {
            JOptionPane.showMessageDialog(parentDialog, "Invalid question format.");
            return;
        }
        
        String question = parts[0];
        String optionA = parts[1];
        String optionB = parts[2];
        String optionC = parts[3];
        String optionD = parts[4];
        String correctAnswer = parts.length > 5 ? parts[5] : "A";
        
        // Create edit dialog
        JDialog editDialog = new JDialog(parentDialog, "Edit Question", true);
        editDialog.setSize(500, 400);
        editDialog.setLocationRelativeTo(parentDialog);
        
        JPanel editPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Question field
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        editPanel.add(new JLabel("Question:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        JTextField questionField = new JTextField(question, 30);
        editPanel.add(questionField, gbc);
        
        // Options
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        editPanel.add(new JLabel("Option A:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        JTextField optionAField = new JTextField(optionA, 30);
        editPanel.add(optionAField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        editPanel.add(new JLabel("Option B:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        JTextField optionBField = new JTextField(optionB, 30);
        editPanel.add(optionBField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        editPanel.add(new JLabel("Option C:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        JTextField optionCField = new JTextField(optionC, 30);
        editPanel.add(optionCField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        editPanel.add(new JLabel("Option D:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        JTextField optionDField = new JTextField(optionD, 30);
        editPanel.add(optionDField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        editPanel.add(new JLabel("Correct Answer:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        JComboBox<String> answerCombo = new JComboBox<>(new String[]{"A", "B", "C", "D"});
        answerCombo.setSelectedItem(correctAnswer);
        editPanel.add(answerCombo, gbc);
        
        // Button panel
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton saveBtn = new JButton("Save Changes");
        saveBtn.addActionListener(e -> {
            String newQuestion = questionField.getText().trim();
            String newOptionA = optionAField.getText().trim();
            String newOptionB = optionBField.getText().trim();
            String newOptionC = optionCField.getText().trim();
            String newOptionD = optionDField.getText().trim();
            String newAnswer = (String) answerCombo.getSelectedItem();
            
            if (newQuestion.isEmpty() || newOptionA.isEmpty() || newOptionB.isEmpty() || 
                newOptionC.isEmpty() || newOptionD.isEmpty()) {
                JOptionPane.showMessageDialog(editDialog, "Please fill in all fields.");
                return;
            }
            
            if (QuizService.updateQuestion(originalQuestion, newQuestion, newOptionA, 
                    newOptionB, newOptionC, newOptionD, newAnswer)) {
                JOptionPane.showMessageDialog(editDialog, "Question updated successfully!");
                editDialog.dispose();
                parentDialog.dispose();
                showQuestionsManagement(); // Refresh the list
            } else {
                JOptionPane.showMessageDialog(editDialog, "Failed to update question.");
            }
        });
        
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> editDialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        editPanel.add(buttonPanel, gbc);
        
        editDialog.add(editPanel);
        editDialog.setVisible(true);
    }
    
    private void showAddQuestionDialog() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        JTextField questionField = new JTextField(30);
        JTextField optionA = new JTextField(20);
        JTextField optionB = new JTextField(20);
        JTextField optionC = new JTextField(20);
        JTextField optionD = new JTextField(20);
        
        String[] correctOptions = {"A", "B", "C", "D"};
        javax.swing.JComboBox<String> correctAnswer = new javax.swing.JComboBox<>(correctOptions);
        
        panel.add(new JLabel("Question:"));
        panel.add(questionField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JLabel("Option A:"));
        panel.add(optionA);
        panel.add(new JLabel("Option B:"));
        panel.add(optionB);
        panel.add(new JLabel("Option C:"));
        panel.add(optionC);
        panel.add(new JLabel("Option D:"));
        panel.add(optionD);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JLabel("Correct Answer:"));
        panel.add(correctAnswer);
        
        int result = javax.swing.JOptionPane.showConfirmDialog(this, panel, 
            "Add New Question", javax.swing.JOptionPane.OK_CANCEL_OPTION);
        
        if (result == javax.swing.JOptionPane.OK_OPTION) {
            String question = questionField.getText().trim();
            String a = optionA.getText().trim();
            String b = optionB.getText().trim();
            String c = optionC.getText().trim();
            String d = optionD.getText().trim();
            char correct = correctAnswer.getSelectedItem().toString().charAt(0);
            
            if (!question.isEmpty() && !a.isEmpty() && !b.isEmpty() && !c.isEmpty() && !d.isEmpty()) {
                QuizService.addQuestion(question, a, b, c, d, correct);
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Question added successfully!", "Success", 
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Please fill all fields!", "Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void showAllScores() {
        List<String> allScores = Leaderboard.getAllScores();
        StringBuilder scoreText = new StringBuilder("All Scores:\n\n");
        
        if (allScores.isEmpty()) {
            scoreText.append("No scores available.");
        } else {
            for (String scoreEntry : allScores) {
                scoreText.append(scoreEntry).append("\n");
            }
        }
        
        javax.swing.JOptionPane.showMessageDialog(this, scoreText.toString(), 
            "All Scores", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void clearAllScores() {
        int result = javax.swing.JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to clear all scores?\nThis action cannot be undone!", 
            "Confirm Clear Scores", javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.WARNING_MESSAGE);
        
        if (result == javax.swing.JOptionPane.YES_OPTION) {
            Leaderboard.clearAllScores();
            javax.swing.JOptionPane.showMessageDialog(this, 
                "All scores have been cleared!", "Success", 
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void initSettingsPanel() {
        // TODO: Implement settings panel initialization
    }
    // GUI panels and components
    private final JPanel mainPanel;
    private String loggedInUsername = "";
    private final CardLayout cardLayout;
    private JPanel adminPanel;
    private JPanel loginPanel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel loginMessageLabel;
    private int currentQuestion;
    private int score;
    private List<Question> questions;
    private javax.swing.JTextArea questionArea;
    private JRadioButton[] options;
    private ButtonGroup group;
    private JButton nextButton;
    private JLabel scoreLabel;
    private JPanel leaderboardPanel;
    private JLabel leaderboardTitle;
    private JPanel leaderboardListPanel;

    public QuizAppGUI() {
        setSize(800, 600); // Make frame larger
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        add(mainPanel);
        initLoginPanel();
        initMenu();
        initQuizPanel();
        initScorePanel();
        initLeaderboardPanel();
        initAdminPanel();
        initSettingsPanel(); // Initialize the settings panel
    cardLayout.show(mainPanel, "login");
    // End of constructor

    // --- All methods below are unique and inside the class body ---
    // (Only one version of each method, all logic inside method bodies)

    // [Insert all unique methods from previous reads here, no duplicates, all inside class body]

    // All login/register panel logic should be inside initLoginPanel()
    }

    private void initMenu() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        JLabel welcomeLabel = new JLabel("Welcome to Java QuizApp!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 32));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        menu.add(welcomeLabel);
        menu.add(Box.createVerticalStrut(30));

        JButton startQuiz = new JButton("Start Quiz");
        startQuiz.setAlignmentX(Component.CENTER_ALIGNMENT);
        startQuiz.addActionListener(_ -> {
            startQuiz();
            cardLayout.show(mainPanel, "quiz");
        });
        menu.add(startQuiz);
        menu.add(Box.createVerticalStrut(20));

        JButton leaderboardBtn = new JButton("Leaderboard");
        leaderboardBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        leaderboardBtn.addActionListener(_ -> {
            showLeaderboard(Leaderboard.getTopScores());
            cardLayout.show(mainPanel, "leaderboard");
        });
        menu.add(leaderboardBtn);
        menu.add(Box.createVerticalStrut(20));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.addActionListener(_ -> {
            score = 0;
            currentQuestion = 0;
            cardLayout.show(mainPanel, "login");
        });
        menu.add(logoutBtn);

        mainPanel.add(menu, "menu");
    }

    private void initLeaderboardPanel() {
        leaderboardPanel = new JPanel();
        leaderboardPanel.setLayout(new BoxLayout(leaderboardPanel, BoxLayout.Y_AXIS));
        leaderboardPanel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));
        leaderboardTitle = new JLabel("Leaderboard", SwingConstants.CENTER);
        leaderboardTitle.setFont(new Font("Arial", Font.BOLD, 32));
        leaderboardTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        leaderboardPanel.add(leaderboardTitle);
        leaderboardPanel.add(Box.createVerticalStrut(20));
        leaderboardListPanel = new JPanel();
        leaderboardListPanel.setLayout(new BoxLayout(leaderboardListPanel, BoxLayout.Y_AXIS));
        leaderboardListPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        leaderboardPanel.add(leaderboardListPanel);
        JButton backButton = new JButton("Back to Menu");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));
        leaderboardPanel.add(Box.createVerticalStrut(10));
        leaderboardPanel.add(backButton);
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.addActionListener(_ -> {
            score = 0;
            currentQuestion = 0;
            cardLayout.show(mainPanel, "login");
        });
        leaderboardPanel.add(Box.createVerticalStrut(10));
        leaderboardPanel.add(logoutBtn);
        mainPanel.add(leaderboardPanel, "leaderboard");
    }

    private void initQuizPanel() {
        JPanel quiz = new JPanel();
        quiz.setLayout(new BoxLayout(quiz, BoxLayout.Y_AXIS));
        quiz.setAlignmentX(Component.CENTER_ALIGNMENT);
        quiz.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));
        questionArea = new javax.swing.JTextArea();
        questionArea.setFont(new Font("Arial", Font.BOLD, 28));
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setEditable(false);
        questionArea.setOpaque(false);
        questionArea.setFocusable(false);
        questionArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        questionArea.setMaximumSize(new java.awt.Dimension(1000, 120));
        questionArea.setPreferredSize(new java.awt.Dimension(1000, 120));
        quiz.add(Box.createVerticalStrut(20));
        quiz.add(questionArea);
        quiz.add(Box.createVerticalStrut(20));
        options = new JRadioButton[4];
        group = new ButtonGroup();
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setOpaque(false);
        optionsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            options[i].setFont(new Font("Arial", Font.PLAIN, 22));
            options[i].setHorizontalAlignment(SwingConstants.CENTER);
            options[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            optionsPanel.add(options[i]);
            group.add(options[i]);
            optionsPanel.add(Box.createVerticalStrut(12));
        }
        quiz.add(optionsPanel);
        quiz.add(Box.createVerticalStrut(20));
        nextButton = new JButton("Next");
        nextButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextButton.addActionListener(_ -> nextQuestion());
        quiz.add(nextButton);
        mainPanel.add(quiz, "quiz");
    }

    private void initScorePanel() {
        JPanel scorePanel = new JPanel(new BorderLayout());
        scoreLabel = new JLabel("Score", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scorePanel.add(scoreLabel, BorderLayout.CENTER);
        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));
        scorePanel.add(backButton, BorderLayout.SOUTH);
        mainPanel.add(scorePanel, "score");
    }

    private void startQuiz() {
        // Load random questions from DB (can repeat between quizzes but not within a quiz)
        questions = QuizService.getRandomQuestions(10);
        currentQuestion = 0;
        score = 0;
        showQuestion();
        cardLayout.show(mainPanel, "quiz");
    }

    private void showQuestion() {
        if (currentQuestion < questions.size()) {
            Question q = questions.get(currentQuestion);
            String text = q.getQuestion();
            questionArea.setText("Q" + (currentQuestion + 1) + ": " + text);
            options[0].setText("A) " + q.getOptionA());
            options[1].setText("B) " + q.getOptionB());
            options[2].setText("C) " + q.getOptionC());
            options[3].setText("D) " + q.getOptionD());
            group.clearSelection();
            nextButton.setText(currentQuestion == questions.size() - 1 ? "Finish" : "Next");
        }
    }

    private void nextQuestion() {
        if (currentQuestion < questions.size()) {
            Question q = questions.get(currentQuestion);
            char correct = q.getCorrect();
            int selected = -1;
            for (int i = 0; i < 4; i++) {
                if (options[i].isSelected()) {
                    selected = i;
                    break;
                }
            }
            if (selected != -1) {
                char answer = (char)('A' + selected);
                if (answer == correct) score++;
            }
            currentQuestion++;
            if (currentQuestion < questions.size()) {
                showQuestion();
            } else {
                scoreLabel.setText("Your Score: " + score + "/" + questions.size());
                // Save score to DB for leaderboard
                QuizService.saveScore(loggedInUsername, score);
                cardLayout.show(mainPanel, "score");
                // Show leaderboard after score panel (2s delay)
                javax.swing.Timer timer = new javax.swing.Timer(2000, _ -> {
                    showLeaderboard(Leaderboard.getTopScores());
                });
                timer.setRepeats(false);
                timer.start();
            }
        }
    }

    private void showLeaderboard(List<String> topScores) {
        leaderboardListPanel.removeAll();
        for (String entry : topScores) {
            JLabel scoreEntry = new JLabel(entry, SwingConstants.CENTER);
            scoreEntry.setFont(new Font("Arial", Font.PLAIN, 20));
            scoreEntry.setAlignmentX(Component.CENTER_ALIGNMENT);
            leaderboardListPanel.add(scoreEntry);
            leaderboardListPanel.add(Box.createVerticalStrut(8));
        }
        leaderboardListPanel.revalidate();
        leaderboardListPanel.repaint();
        cardLayout.show(mainPanel, "leaderboard");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            QuizAppGUI gui = new QuizAppGUI();
            gui.setVisible(true);
        });
    }
}
