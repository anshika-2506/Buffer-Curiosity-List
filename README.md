# 📝 TodoApp - Professional Java To-Do List Application

[![Java](https://img.shields.io/badge/Java-19+-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![GitHub Issues](https://img.shields.io/github/issues/anshika-2506/To-Do-List)](https://github.com/anshika-2506/To-Do-List/issues)
[![GitHub Stars](https://img.shields.io/github/stars/anshika-2506/To-Do-List)](https://github.com/anshika-2506/To-Do-List/stargazers)

A comprehensive console-based To-Do List application built in Java, demonstrating Object-Oriented Programming principles, file I/O operations, and professional software development practices.

![TodoApp Demo](https://img.shields.io/badge/Status-Fully%20Functional-brightgreen)

## 🎯 Project Overview

This project is designed for BTech students and Java learners to master:
- **Object-Oriented Programming (OOP)** concepts
- **File I/O operations** for data persistence
- **Exception handling** and error management
- **Clean code practices** and documentation
- **User interface design** for console applications
- **Software testing** and quality assurance

## 🚀 Features

### Core Features
- ✅ **Add Tasks** - Create new tasks with title, description, priority, and due date
- ✅ **View Tasks** - Display all tasks, pending tasks, completed tasks, or by priority
- ✅ **Mark Complete** - Toggle task completion status
- ✅ **Delete Tasks** - Remove unwanted tasks
- ✅ **Search Tasks** - Find tasks by title or description
- ✅ **Statistics** - View task completion statistics and priority breakdown

### Advanced Features
- 🔄 **Data Persistence** - Automatic save/load using CSV files
- 📊 **Priority System** - High, Medium, Low priority levels
- 📅 **Due Dates** - Optional due date tracking
- 🔍 **Search Functionality** - Search across titles and descriptions
- 💾 **Backup System** - Create backups of your data
- 📤 **Export** - Export tasks to text files
- 🧹 **Bulk Operations** - Remove all completed tasks, clear all tasks

## 📁 Project Structure

```
TodoApp/
├── src/
│   ├── Task.java           # Task model class
│   ├── TodoList.java       # Task collection manager
│   ├── FileManager.java    # File I/O operations
│   └── TodoApp.java        # Main application class
├── data/                   # Auto-created for data files
│   └── tasks.csv          # Task data storage
└── README.md              # This documentation
```

## 🏗️ Class Design & OOP Concepts

### 1. Task Class
**Demonstrates:** Encapsulation, Enums, Static methods
- Private fields with public getters/setters
- Enum for Priority levels
- CSV serialization/deserialization
- Input validation and data formatting

### 2. TodoList Class
**Demonstrates:** Composition, Collections, Stream API
- Manages collection of Task objects
- CRUD operations (Create, Read, Update, Delete)
- Filtering and sorting capabilities
- Statistics calculation

### 3. FileManager Class
**Demonstrates:** File I/O, Exception Handling, Path management
- CSV file operations
- Error handling and recovery
- Backup functionality
- Directory management

### 4. TodoApp Class
**Demonstrates:** Main application flow, User interaction, Input validation
- Console-based user interface
- Menu-driven navigation
- Input validation and error handling
- Application lifecycle management

## 🚀 Quick Start

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Git (for cloning the repository)
- Command line access

### Installation & Setup

1. **Clone the Repository**
```bash
git clone https://github.com/anshika-2506/To-Do-List.git
cd To-Do-List
```

2. **Compile the Application**
```bash
# Navigate to the src directory
cd src

# Compile all Java files
javac *.java
```

3. **Run the Application**
```bash
# Run the main application
java TodoApp

# Or run the demo version
java TodoAppDemo

# Or run the unit tests
java TodoAppTest
```

4. **Alternative: Use the Batch Script (Windows)**
```bash
# From the project root directory
run.bat
```

## 📖 Usage Guide

### Main Menu Options

1. **Add New Task**
   - Enter task title (required)
   - Add description (optional)
   - Select priority (High/Medium/Low)
   - Set due date (optional, format: YYYY-MM-DD)

2. **View All Tasks**
   - View all tasks
   - View pending tasks only
   - View completed tasks only
   - View tasks sorted by priority

3. **Mark Task Complete/Incomplete**
   - Toggle completion status of any task
   - Shows current status before change

4. **Delete Task**
   - Remove tasks permanently
   - Requires confirmation for safety

5. **Search Tasks**
   - Search by title or description
   - Case-insensitive search

6. **View Statistics**
   - Total, completed, and pending task counts
   - Completion percentage
   - Priority breakdown

7. **Advanced Options**
   - Remove all completed tasks
   - Export tasks to text file
   - Create data backup
   - View file information
   - Clear all tasks

## 💡 Learning Points & Explanations

### Object-Oriented Programming Concepts

#### 1. Encapsulation
```java
// Private fields with public methods for controlled access
private String title;
private boolean isCompleted;

public String getTitle() { return title; }
public void setTitle(String title) { 
    if (title != null && !title.trim().isEmpty()) {
        this.title = title.trim();
    }
}
```

#### 2. Composition
```java
// TodoList "has-a" collection of Task objects
private List<Task> tasks;
```

#### 3. Static Methods and Fields
```java
// Static field for auto-generating unique IDs
private static int nextId = 1;

// Static method for creating objects from data
public static Task fromCSV(String csvLine)
```

#### 4. Enums
```java
// Type-safe constants with behavior
public enum Priority {
    LOW("Low"), MEDIUM("Medium"), HIGH("High");
    // ... enum methods
}
```

### File I/O Concepts

#### 1. Path Management
```java
// Using modern Path API instead of File class
private Path filePath;
this.filePath = Paths.get(DATA_DIRECTORY, filename);
```

#### 2. Exception Handling
```java
try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
    // File operations
} catch (IOException e) {
    System.err.println("Error: " + e.getMessage());
    return false;
}
```

#### 3. Try-with-Resources
```java
// Automatic resource management
try (BufferedReader reader = Files.newBufferedReader(filePath)) {
    // Resources automatically closed
}
```

## 🧪 Testing Your Application

### Manual Testing Checklist

1. **Basic Operations**
   - [ ] Add a task with all fields
   - [ ] Add a task with minimal fields
   - [ ] View tasks in different modes
   - [ ] Mark tasks complete/incomplete
   - [ ] Delete tasks

2. **Data Persistence**
   - [ ] Add tasks and restart application
   - [ ] Verify tasks are loaded correctly
   - [ ] Check data file creation

3. **Error Handling**
   - [ ] Enter invalid menu choices
   - [ ] Try to delete non-existent tasks
   - [ ] Enter invalid dates
   - [ ] Test with empty inputs

4. **Advanced Features**
   - [ ] Search functionality
   - [ ] Export to text file
   - [ ] Create backups
   - [ ] View statistics

## 🎓 Professional Tips

### 1. Code Organization
- **Single Responsibility**: Each class has one main purpose
- **Separation of Concerns**: UI, business logic, and data access are separate
- **Consistent Naming**: Use descriptive names for variables and methods

### 2. Error Handling
- **Graceful Degradation**: Application continues running despite errors
- **User-Friendly Messages**: Clear error messages for users
- **Logging**: Important events are logged to console

### 3. Input Validation
- **Defensive Programming**: Validate all user inputs
- **Type Safety**: Use appropriate data types and enums
- **Boundary Checking**: Handle edge cases

### 4. Documentation
- **Javadoc Comments**: Document public methods and classes
- **Inline Comments**: Explain complex logic
- **README Files**: Provide usage instructions

## 🔧 Possible Enhancements

### Beginner Level
- Add task categories/tags
- Implement task editing
- Add keyboard shortcuts
- Improve date input validation

### Intermediate Level
- Add recurring tasks
- Implement task dependencies
- Create different view themes
- Add task reminders

### Advanced Level
- GUI version using JavaFX or Swing
- Database integration (SQLite)
- Multi-user support
- Web interface using Spring Boot
- Mobile app integration

## 📚 Key Java Concepts Demonstrated

1. **Classes and Objects** - Task, TodoList, FileManager
2. **Encapsulation** - Private fields with public methods
3. **Inheritance** - Extending Object class, overriding toString()
4. **Polymorphism** - Method overloading in constructors
5. **Abstraction** - Interface-like design patterns
6. **Collections** - ArrayList, Stream API operations
7. **Exception Handling** - Try-catch blocks, custom error handling
8. **File I/O** - Reading/writing files, path management
9. **Date/Time API** - LocalDate usage
10. **String Processing** - Formatting, validation, parsing

## 🤝 Contributing

We welcome contributions from the community! This project is perfect for:
- **Students** learning Java and OOP concepts
- **Developers** wanting to practice clean code principles
- **Educators** looking for teaching examples

### How to Contribute

1. **Fork the Repository**
   ```bash
   # Click the "Fork" button on GitHub
   # Then clone your fork
   git clone https://github.com/YOUR_USERNAME/To-Do-List.git
   ```

2. **Create a Feature Branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

3. **Make Your Changes**
   - Add new features
   - Fix bugs
   - Improve documentation
   - Add tests

4. **Test Your Changes**
   ```bash
   # Run the unit tests
   java TodoAppTest

   # Test the application manually
   java TodoApp
   ```

5. **Commit and Push**
   ```bash
   git add .
   git commit -m "Add: your descriptive commit message"
   git push origin feature/your-feature-name
   ```

6. **Create a Pull Request**
   - Go to GitHub and create a pull request
   - Describe your changes clearly
   - Wait for review and feedback

### Contribution Ideas
- 🎨 **UI Improvements**: Add colors, better formatting
- 🔧 **New Features**: Task categories, reminders, recurring tasks
- 🧪 **Testing**: More comprehensive unit tests
- 📚 **Documentation**: Better examples, tutorials
- 🚀 **Performance**: Optimize file I/O, memory usage
- 🌐 **Internationalization**: Multi-language support

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

### MIT License Summary
- ✅ Commercial use
- ✅ Modification
- ✅ Distribution
- ✅ Private use
- ❌ Liability
- ❌ Warranty

## 🌟 Acknowledgments

- **Java Community** for excellent documentation and resources
- **BTech Students** who inspired this educational project
- **Open Source Contributors** for best practices and examples
- **Oracle** for the Java platform

## 📞 Support & Contact

- 🐛 **Bug Reports**: [Create an Issue](https://github.com/anshika-2506/To-Do-List/issues)
- 💡 **Feature Requests**: [Create an Issue](https://github.com/anshika-2506/To-Do-List/issues)
- 📧 **Questions**: Use GitHub Discussions or Issues
- ⭐ **Like the project?** Give it a star on GitHub!

---

**Happy Coding! 🚀**

*Remember: The best way to learn programming is by writing code, making mistakes, and fixing them. Don't be afraid to experiment with this codebase!*
