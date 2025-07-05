import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * TodoApp - Main application class with console-based user interface
 * This class demonstrates the main method, user input handling, and application flow
 * It ties together all the other classes to create a complete application
 */
public class TodoApp {
    // Instance variables
    private TodoList todoList;
    private FileManager fileManager;
    private Scanner scanner;
    private boolean isRunning;
    
    // Constants for menu options
    private static final int ADD_TASK = 1;
    private static final int VIEW_TASKS = 2;
    private static final int MARK_COMPLETE = 3;
    private static final int DELETE_TASK = 4;
    private static final int SEARCH_TASKS = 5;
    private static final int VIEW_STATISTICS = 6;
    private static final int ADVANCED_OPTIONS = 7;
    private static final int EXIT = 8;
    
    /**
     * Constructor - initializes the application
     */
    public TodoApp() {
        this.todoList = new TodoList();
        this.fileManager = new FileManager();
        this.scanner = new Scanner(System.in);
        this.isRunning = true;
    }
    
    /**
     * Main method - entry point of the application
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("    WELCOME TO YOUR PERSONAL TODO APP");
        System.out.println("=".repeat(50));
        
        TodoApp app = new TodoApp();
        app.loadData();
        app.run();
    }
    
    /**
     * Load existing data from file
     */
    private void loadData() {
        System.out.println("Loading your tasks...");
        this.todoList = fileManager.loadTodoList();
        System.out.println();
    }
    
    /**
     * Save data to file
     */
    private void saveData() {
        System.out.println("Saving your tasks...");
        if (fileManager.saveTodoList(todoList)) {
            System.out.println("Tasks saved successfully!");
        } else {
            System.out.println("Warning: Could not save tasks to file.");
        }
    }
    
    /**
     * Main application loop
     */
    public void run() {
        while (isRunning) {
            displayMainMenu();
            int choice = getMenuChoice();
            processMenuChoice(choice);
            
            if (isRunning) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
                clearScreen();
            }
        }
        
        // Save data before exiting
        saveData();
        System.out.println("\nThank you for using TodoApp! Goodbye!");
        scanner.close();
    }
    
    /**
     * Display the main menu
     */
    private void displayMainMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. Add New Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Mark Task Complete/Incomplete");
        System.out.println("4. Delete Task");
        System.out.println("5. Search Tasks");
        System.out.println("6. View Statistics");
        System.out.println("7. Advanced Options");
        System.out.println("8. Exit");
        System.out.println("=".repeat(40));
        System.out.print("Enter your choice (1-8): ");
    }
    
    /**
     * Get user's menu choice with input validation
     */
    private int getMenuChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice >= 1 && choice <= 8) {
                return choice;
            } else {
                System.out.println("Please enter a number between 1 and 8.");
                return getMenuChoice();
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return getMenuChoice();
        }
    }
    
    /**
     * Process the user's menu choice
     */
    private void processMenuChoice(int choice) {
        switch (choice) {
            case ADD_TASK:
                addNewTask();
                break;
            case VIEW_TASKS:
                viewTasks();
                break;
            case MARK_COMPLETE:
                toggleTaskCompletion();
                break;
            case DELETE_TASK:
                deleteTask();
                break;
            case SEARCH_TASKS:
                searchTasks();
                break;
            case VIEW_STATISTICS:
                viewStatistics();
                break;
            case ADVANCED_OPTIONS:
                showAdvancedOptions();
                break;
            case EXIT:
                isRunning = false;
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
    
    /**
     * Add a new task
     */
    private void addNewTask() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("        ADD NEW TASK");
        System.out.println("=".repeat(30));
        
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();
        
        if (title.isEmpty()) {
            System.out.println("Task title cannot be empty!");
            return;
        }
        
        System.out.print("Enter task description (optional): ");
        String description = scanner.nextLine().trim();
        
        System.out.println("\nSelect priority:");
        System.out.println("1. High");
        System.out.println("2. Medium (default)");
        System.out.println("3. Low");
        System.out.print("Enter choice (1-3, or press Enter for Medium): ");
        
        Task.Priority priority = Task.Priority.MEDIUM;
        String priorityInput = scanner.nextLine().trim();
        if (!priorityInput.isEmpty()) {
            try {
                int priorityChoice = Integer.parseInt(priorityInput);
                switch (priorityChoice) {
                    case 1: priority = Task.Priority.HIGH; break;
                    case 2: priority = Task.Priority.MEDIUM; break;
                    case 3: priority = Task.Priority.LOW; break;
                    default: 
                        System.out.println("Invalid choice. Using Medium priority.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Using Medium priority.");
            }
        }
        
        System.out.print("Enter due date (YYYY-MM-DD, or press Enter to skip): ");
        String dueDateInput = scanner.nextLine().trim();
        LocalDate dueDate = null;
        
        if (!dueDateInput.isEmpty()) {
            try {
                dueDate = LocalDate.parse(dueDateInput);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Due date not set.");
            }
        }
        
        Task newTask = todoList.addTask(title, description, priority, dueDate);
        System.out.println("\n✓ Task added successfully!");
        System.out.println("Task ID: " + newTask.getId());
        System.out.println("Title: " + newTask.getTitle());
        System.out.println("Priority: " + newTask.getPriority());
    }
    
    /**
     * View all tasks with different display options
     */
    private void viewTasks() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("        VIEW TASKS");
        System.out.println("=".repeat(30));
        
        if (todoList.isEmpty()) {
            System.out.println("Your todo list is empty!");
            System.out.println("Use option 1 to add your first task.");
            return;
        }
        
        System.out.println("1. View All Tasks");
        System.out.println("2. View Pending Tasks Only");
        System.out.println("3. View Completed Tasks Only");
        System.out.println("4. View by Priority");
        System.out.print("Choose view option (1-4): ");
        
        try {
            int viewChoice = Integer.parseInt(scanner.nextLine().trim());
            List<Task> tasksToShow;
            
            switch (viewChoice) {
                case 1:
                    tasksToShow = todoList.getAllTasks();
                    System.out.println("\n=== ALL TASKS ===");
                    break;
                case 2:
                    tasksToShow = todoList.getPendingTasks();
                    System.out.println("\n=== PENDING TASKS ===");
                    break;
                case 3:
                    tasksToShow = todoList.getCompletedTasks();
                    System.out.println("\n=== COMPLETED TASKS ===");
                    break;
                case 4:
                    tasksToShow = todoList.getTasksSortedByPriority();
                    System.out.println("\n=== TASKS BY PRIORITY ===");
                    break;
                default:
                    System.out.println("Invalid choice. Showing all tasks.");
                    tasksToShow = todoList.getAllTasks();
            }
            
            if (tasksToShow.isEmpty()) {
                System.out.println("No tasks to display in this category.");
            } else {
                displayTaskList(tasksToShow);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Showing all tasks.");
            displayTaskList(todoList.getAllTasks());
        }
    }
    
    /**
     * Helper method to display a list of tasks
     */
    private void displayTaskList(List<Task> tasks) {
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(tasks.get(i).toString());
            if (i < tasks.size() - 1) {
                System.out.println("-".repeat(40));
            }
        }
    }
    
    /**
     * Toggle task completion status
     */
    private void toggleTaskCompletion() {
        System.out.println("\n" + "=".repeat(35));
        System.out.println("    MARK TASK COMPLETE/INCOMPLETE");
        System.out.println("=".repeat(35));
        
        if (todoList.isEmpty()) {
            System.out.println("No tasks available!");
            return;
        }
        
        // Show current tasks with IDs
        System.out.println("Current tasks:");
        displayTaskList(todoList.getAllTasks());
        
        System.out.print("\nEnter task ID to toggle completion: ");
        try {
            int taskId = Integer.parseInt(scanner.nextLine().trim());
            
            Task task = todoList.findTaskById(taskId);
            if (task == null) {
                System.out.println("Task with ID " + taskId + " not found!");
                return;
            }
            
            boolean wasCompleted = task.isCompleted();
            todoList.toggleTaskCompletion(taskId);
            
            String status = wasCompleted ? "incomplete" : "complete";
            System.out.println("✓ Task marked as " + status + "!");
            System.out.println("Task: " + task.getTitle());
            
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid task ID number.");
        }
    }
    
    /**
     * Delete a task
     */
    private void deleteTask() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("        DELETE TASK");
        System.out.println("=".repeat(30));
        
        if (todoList.isEmpty()) {
            System.out.println("No tasks to delete!");
            return;
        }
        
        // Show current tasks
        System.out.println("Current tasks:");
        displayTaskList(todoList.getAllTasks());
        
        System.out.print("\nEnter task ID to delete: ");
        try {
            int taskId = Integer.parseInt(scanner.nextLine().trim());
            
            Task task = todoList.findTaskById(taskId);
            if (task == null) {
                System.out.println("Task with ID " + taskId + " not found!");
                return;
            }
            
            System.out.println("Are you sure you want to delete this task?");
            System.out.println("Title: " + task.getTitle());
            System.out.print("Type 'yes' to confirm: ");
            
            String confirmation = scanner.nextLine().trim().toLowerCase();
            if (confirmation.equals("yes")) {
                todoList.removeTask(taskId);
                System.out.println("✓ Task deleted successfully!");
            } else {
                System.out.println("Task deletion cancelled.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid task ID number.");
        }
    }
    
    /**
     * Search tasks by title or description
     */
    private void searchTasks() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("        SEARCH TASKS");
        System.out.println("=".repeat(30));
        
        if (todoList.isEmpty()) {
            System.out.println("No tasks to search!");
            return;
        }
        
        System.out.print("Enter search term: ");
        String searchTerm = scanner.nextLine().trim();
        
        if (searchTerm.isEmpty()) {
            System.out.println("Search term cannot be empty!");
            return;
        }
        
        List<Task> results = todoList.searchTasks(searchTerm);
        
        if (results.isEmpty()) {
            System.out.println("No tasks found matching '" + searchTerm + "'");
        } else {
            System.out.println("\n=== SEARCH RESULTS ===");
            System.out.println("Found " + results.size() + " task(s) matching '" + searchTerm + "':");
            displayTaskList(results);
        }
    }
    
    /**
     * View task statistics
     */
    private void viewStatistics() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("        STATISTICS");
        System.out.println("=".repeat(30));
        
        System.out.println(todoList.getStatistics());
        
        if (!todoList.isEmpty()) {
            System.out.println("\nPriority Breakdown:");
            System.out.println("  High Priority: " + todoList.getTasksByPriority(Task.Priority.HIGH).size());
            System.out.println("  Medium Priority: " + todoList.getTasksByPriority(Task.Priority.MEDIUM).size());
            System.out.println("  Low Priority: " + todoList.getTasksByPriority(Task.Priority.LOW).size());
        }
    }
    
    /**
     * Show advanced options menu
     */
    private void showAdvancedOptions() {
        System.out.println("\n" + "=".repeat(35));
        System.out.println("        ADVANCED OPTIONS");
        System.out.println("=".repeat(35));
        System.out.println("1. Remove All Completed Tasks");
        System.out.println("2. Export Tasks to Text File");
        System.out.println("3. Create Backup");
        System.out.println("4. View File Information");
        System.out.println("5. Clear All Tasks");
        System.out.println("6. Back to Main Menu");
        System.out.print("Choose option (1-6): ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            processAdvancedOption(choice);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Returning to main menu.");
        }
    }
    
    /**
     * Process advanced option choice
     */
    private void processAdvancedOption(int choice) {
        switch (choice) {
            case 1:
                int removed = todoList.removeCompletedTasks();
                System.out.println("Removed " + removed + " completed task(s).");
                break;
            case 2:
                System.out.print("Enter export filename (e.g., my_tasks.txt): ");
                String filename = scanner.nextLine().trim();
                if (!filename.isEmpty()) {
                    if (fileManager.exportToText(todoList, filename)) {
                        System.out.println("Tasks exported successfully!");
                    }
                }
                break;
            case 3:
                if (fileManager.createBackup()) {
                    System.out.println("Backup created successfully!");
                }
                break;
            case 4:
                System.out.println(fileManager.getFileInfo());
                break;
            case 5:
                System.out.print("Are you sure you want to clear ALL tasks? Type 'yes' to confirm: ");
                if (scanner.nextLine().trim().toLowerCase().equals("yes")) {
                    todoList.clearAllTasks();
                    System.out.println("All tasks cleared!");
                } else {
                    System.out.println("Operation cancelled.");
                }
                break;
            case 6:
                return; // Back to main menu
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    /**
     * Clear screen (works on most terminals)
     */
    private void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[2J\033[H");
            }
        } catch (Exception e) {
            // If clearing doesn't work, just print some newlines
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
}
