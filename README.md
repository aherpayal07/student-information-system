# Student Information System (SIS)

A professional Student Management Desktop Application built with Java Swing and MVC Architecture.

## 🚀 Features
- **CRUD Operations**: Add, Update, Delete, and View Students.
- **Auto GPA**: Automatically calculates GPA based on marks.
- **Search**: Find students quickly by their Numeric ID.
- **Validation**: Ensures marks (0-100), age (15-40), and non-empty fields.
- **Modern UI**: Clean layout using GridBagLayout and professional fonts.
- **PDF Export**: Export student list to PDF (powered by iText).

## 🛠️ Technologies
- **Language**: Java 17
- **Framework**: Java Swing (GUI)
- **Build Tool**: Maven
- **Architecture**: MVC (Model-View-Controller)

## 📥 How to Run
1. Ensure you have **Java 17** and **Maven** installed.
2. Clone the repository.
3. Open terminal in the project folder.
4. Run:
   ```bash
   mvn clean compile
   mvn exec:java