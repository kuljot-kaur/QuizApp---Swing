# Online Quiz Application (Java Swing + MySQL)

## Overview
The Online Quiz App is a desktop application built in Java using Swing for the graphical user interface (GUI). Users can take multiple-choice quizzes at their own pace, view scores immediately, and an admin panel allows management of questions. The application demonstrates OOP principles, Java Swing UI design, and database integration using MySQL.

## Features

### User Features
- Take multiple-choice quizzes at their own pace  
- View scores immediately after submission  
- Navigate between questions easily  
- Leaderboard of high scores  

### Admin Features
- Add, edit, or delete quiz questions  
- Organize questions by category or difficulty  
- View quiz statistics  

### Technical Features
- GUI: Java Swing components (JFrame, JPanel, JButton, JLabel, JTable)  
- OOP Design: Classes for Question, Quiz, User, and Admin  
- Database: MySQL for storing questions, users, and scores  

## Technology Stack
- Language: Java  
- UI: Swing (JFrame, JPanel, JButton, JLabel, JTable)  
- Database: MySQL  
- IDE: VS Code, IntelliJ IDEA, or Eclipse  


## Getting Started

### Prerequisites
- Java JDK 11+ installed  
- MySQL database installed and running  
- IDE (VS Code, IntelliJ IDEA, or Eclipse)

### Setup Instructions
1. Create a MySQL database named `quizapp`  
2. Run the SQL scripts (if provided) to create the required tables for questions, users, and scores  
3. Update the database connection settings in your Java backend (username, password, URL)  

### Running the Application
1. Clone the repository:  
   `git clone <your-repo-url>`  
2. Navigate to the project directory:  
   `cd OnlineQuizApp/src`  
3. Compile the code:  
   `javac com/quizapp/**/*.java`  
4. Run the application:  
   `java com.quizapp.Main`  

## Future Improvements
- Add user authentication and profiles  
- Randomized quizzes  
- GUI enhancements like progress bars and animations  
- Export leaderboard to CSV or PDF  

## Contribution
1. Fork the repository  
2. Create a new branch (`git checkout -b feature/YourFeature`)  
3. Commit your changes (`git commit -m "Add new feature"`)  
4. Push to the branch (`git push origin feature/YourFeature`)  
5. Open a pull request  

