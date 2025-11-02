# 🎯 Career Recommendation System

A **Java + MySQL-based Career Recommendation System** that helps users discover suitable career paths based on their interests and skills.  
This project demonstrates **Core Java + JDBC integration with MySQL**, focusing on database connectivity, CRUD operations, and simple recommendation logic.

---

## 🚀 Features

- Collects user interests and educational background
- Matches users to the best-suited career paths stored in the database
- Allows adding, viewing, and updating career data
- Uses **JDBC** for database communication
- Simple console-based interface (no external frameworks)
- Follows modular architecture: Model, Service, and Database layers

---

## 🧠 Technologies Used

| Component | Technology |
|------------|-------------|
| Programming Language | Java (Core Java, OOPs) |
| Database | MySQL |
| Connectivity | JDBC (Java Database Connectivity) |
| IDE (Recommended) | Eclipse |

---

## ⚙️ How It Works

1. User enters interests or keywords (like *technology*, *design*, *finance*).
2. Application queries the database for careers matching those keywords.
3. Matching results are displayed with job titles and short descriptions.

---

## 🧩 Project Structure
```
CareerRecommendationSystem/
 ├── src/
 │    ├── util/
 │    │     └── DBConnection.java
 │    ├── model/
 │    │     ├── User.java
 │    │     └── Career.java
 │    ├── dao/
 │    │     ├── UserDAO.java
 │    │     └── CareerDAO.java
 │    └── main/
 │          └── App.java
 ├── lib/
 │    └── mysql-connector-j-8.3.0.jar
 └── schema.sql
```


---

## 🗄 Database Setup (MySQL)

1. Open MySQL and create a database:
   ```sql
   CREATE DATABASE career_db;
   USE career_db;
   ```

2. Create the careers table:
   ```

   CREATE TABLE careers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    description VARCHAR(255),
    keywords VARCHAR(255)
    );```

3. Insert sample data:

  ```
  INSERT INTO careers (title, description, keywords)
  VALUES
  ('Software Engineer', 'Develops software and applications.', 'coding,technology,java'),
  ('Graphic Designer', 'Creates visuals and designs.', 'creativity,design,art'),
  ('Data Analyst', 'Analyzes and interprets data.', 'analytics,math,excel');
  ```

4. Update your database credentials in DatabaseConnection.java:

  ```
  private static final String URL = "jdbc:mysql://localhost:3306/career_db";
  private static final String USER = "root";
  private static final String PASSWORD = "yourpassword";
  ```


## ✨ Future Improvements

- Add a simple Swing / JavaFX UI or a minimal web front-end
- Improve recommendation scoring (weights, multi-keyword matching)
- Add user authentication and admin panel to manage careers
