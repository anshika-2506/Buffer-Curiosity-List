# Contributing to TodoApp

Thank you for your interest in contributing to TodoApp! This document provides guidelines and information for contributors.

## 🎯 Project Goals

TodoApp is designed as an educational project to help students learn:
- Java programming fundamentals
- Object-Oriented Programming principles
- File I/O operations
- Software testing practices
- Clean code principles

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher
- Git
- Text editor or IDE (VS Code, IntelliJ IDEA, Eclipse)
- Basic understanding of Java and OOP concepts

### Setting Up Development Environment

1. **Fork and Clone**
   ```bash
   # Fork the repository on GitHub
   git clone https://github.com/YOUR_USERNAME/To-Do-List.git
   cd To-Do-List
   ```

2. **Compile and Test**
   ```bash
   cd src
   javac *.java
   java TodoAppTest  # Run unit tests
   java TodoApp      # Test the application
   ```

## 📝 Contribution Types

### 🐛 Bug Reports
- Use the GitHub issue template
- Include steps to reproduce
- Provide expected vs actual behavior
- Include Java version and OS information

### 💡 Feature Requests
- Check existing issues first
- Describe the feature clearly
- Explain the use case and benefits
- Consider educational value for students

### 🔧 Code Contributions
- Follow the coding standards below
- Include tests for new features
- Update documentation as needed
- Keep changes focused and atomic

## 📋 Coding Standards

### Java Style Guidelines
- **Naming Conventions**:
  - Classes: `PascalCase` (e.g., `TodoList`, `FileManager`)
  - Methods: `camelCase` (e.g., `addTask`, `toggleCompletion`)
  - Variables: `camelCase` (e.g., `taskId`, `isCompleted`)
  - Constants: `UPPER_SNAKE_CASE` (e.g., `DEFAULT_FILENAME`)

- **Code Organization**:
  - One class per file
  - Logical method ordering (constructors, public methods, private methods)
  - Group related functionality together

- **Documentation**:
  - Javadoc comments for public methods and classes
  - Inline comments for complex logic
  - Clear variable and method names

### Example Code Style
```java
/**
 * Adds a new task to the todo list
 * @param title The task title (required)
 * @param description The task description (optional)
 * @return The created Task object
 */
public Task addTask(String title, String description) {
    // Validate input parameters
    if (title == null || title.trim().isEmpty()) {
        throw new IllegalArgumentException("Task title cannot be empty");
    }
    
    // Create and add the task
    Task task = new Task(title, description);
    tasks.add(task);
    return task;
}
```

## 🧪 Testing Guidelines

### Unit Testing
- Write tests for new features
- Follow the existing test patterns in `TodoAppTest.java`
- Test both success and failure cases
- Use descriptive test method names

### Manual Testing
- Test the console interface thoroughly
- Verify file I/O operations work correctly
- Check error handling and edge cases
- Test on different operating systems if possible

## 📚 Documentation Guidelines

### Code Documentation
- Use Javadoc for public APIs
- Include parameter descriptions and return values
- Document exceptions that may be thrown
- Explain complex algorithms or business logic

### README Updates
- Keep installation instructions current
- Update feature lists when adding functionality
- Include screenshots or examples for new features
- Maintain the learning objectives section

## 🔄 Pull Request Process

### Before Submitting
1. **Test Your Changes**
   ```bash
   javac *.java
   java TodoAppTest  # All tests should pass
   java TodoApp      # Manual testing
   ```

2. **Check Code Quality**
   - Follow coding standards
   - Add appropriate documentation
   - Remove debug code and comments

3. **Update Documentation**
   - Update README if needed
   - Add/update Javadoc comments
   - Update LEARNING_GUIDE.md for educational content

### Pull Request Template
```markdown
## Description
Brief description of changes

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Documentation update
- [ ] Code refactoring

## Testing
- [ ] Unit tests pass
- [ ] Manual testing completed
- [ ] New tests added (if applicable)

## Educational Value
How does this change help students learn?

## Checklist
- [ ] Code follows style guidelines
- [ ] Self-review completed
- [ ] Documentation updated
- [ ] Tests added/updated
```

## 🎓 Educational Contributions

### Learning Resources
- Add code examples with explanations
- Create tutorials for specific concepts
- Improve existing documentation clarity
- Add comments explaining OOP principles

### Feature Ideas for Learning
- **Beginner Level**: Input validation, error messages, basic file operations
- **Intermediate Level**: Design patterns, advanced collections, exception hierarchies
- **Advanced Level**: Concurrency, performance optimization, architectural improvements

## 🏆 Recognition

Contributors will be recognized in:
- README.md acknowledgments section
- GitHub contributors list
- Special mentions for significant educational contributions

## ❓ Questions and Support

- **General Questions**: Create a GitHub Discussion
- **Bug Reports**: Create a GitHub Issue
- **Feature Requests**: Create a GitHub Issue with the "enhancement" label
- **Code Questions**: Comment on specific lines in pull requests

## 📞 Contact

For major contributions or questions about the project direction, feel free to reach out through GitHub issues or discussions.

Thank you for helping make TodoApp a better learning resource for students! 🎉
