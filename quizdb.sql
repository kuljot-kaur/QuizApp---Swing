CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) UNIQUE,
  password VARCHAR(50),
  role ENUM('user', 'admin') DEFAULT 'user'
);

CREATE TABLE questions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  question TEXT,
  option_a VARCHAR(100),
  option_b VARCHAR(100),
  option_c VARCHAR(100),
  option_d VARCHAR(100),
  correct CHAR(1)
);

CREATE TABLE scores (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50),
  score INT,
  date_taken TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO questions (question, option_a, option_b, option_c, option_d, correct) VALUES
('Which keyword is used to inherit a class in Java?', 'extends', 'implements', 'import', 'package', 'A'),
('What is the default value of a boolean variable in Java?', 'true', 'false', 'null', '0', 'B'),
('Which method is the entry point of a Java application?', 'start()', 'main()', 'run()', 'init()', 'B'),
('Which collection guarantees unique elements?', 'ArrayList', 'HashSet', 'LinkedList', 'Vector', 'B'),
('What is the size of int in Java?', '2 bytes', '4 bytes', '8 bytes', 'Depends on OS', 'B');

INSERT INTO questions (question, option_a, option_b, option_c, option_d, correct) VALUES
('Which of these is not a Java primitive type?', 'int', 'float', 'String', 'char', 'C'),
('What does JVM stand for?', 'Java Variable Method', 'Java Virtual Machine', 'Java Visual Model', 'Java Version Manager', 'B'),
('Which interface must be implemented to create a thread in Java?', 'Runnable', 'Serializable', 'Cloneable', 'Comparable', 'A'),
('Which keyword is used to prevent inheritance in Java?', 'static', 'final', 'private', 'protected', 'B'),
('Which package contains the Scanner class?', 'java.util', 'java.io', 'java.lang', 'java.net', 'A');

INSERT INTO questions (question, option_a, option_b, option_c, option_d, correct) VALUES
('Which of the following is not a feature of Java?', 'Object-oriented', 'Platform dependent', 'Robust', 'Secure', 'B'),
('Which operator is used to compare two values?', '==', '=', '!=', '<>', 'A'),
('Which method is used to start a thread execution?', 'start()', 'run()', 'execute()', 'init()', 'A'),
('Which keyword is used to refer to the current object?', 'this', 'super', 'self', 'current', 'A'),
('Which exception is thrown when dividing by zero?', 'NullPointerException', 'ArithmeticException', 'ArrayIndexOutOfBoundsException', 'NumberFormatException', 'B'),
('Which class is the superclass of all classes in Java?', 'Object', 'Class', 'System', 'Main', 'A'),
('Which keyword is used to create an instance of a class?', 'class', 'new', 'instance', 'object', 'B'),
('Which statement is used to exit a loop?', 'break', 'continue', 'return', 'exit', 'A'),
('Which keyword is used to inherit a class?', 'extends', 'implements', 'inherits', 'super', 'A'),
('Which of the following is used to handle exceptions?', 'try-catch', 'if-else', 'for loop', 'switch', 'A');

