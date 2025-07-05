import java.time.LocalDate;

/**
 * Demo version of TodoApp that shows what the interaction would look like
 * This simulates user input to demonstrate the application flow
 */
public class TodoAppDemo {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("    WELCOME TO YOUR PERSONAL TODO APP");
        System.out.println("=".repeat(50));
        
        System.out.println("Loading your tasks...");
        System.out.println("No existing data file found. Starting with empty todo list.");
        System.out.println();
        
        // Create TodoList and FileManager
        TodoList todoList = new TodoList();
        FileManager fileManager = new FileManager();
        
        // Simulate the main menu and user interactions
        demonstrateApplication(todoList, fileManager);
    }
    
    private static void demonstrateApplication(TodoList todoList, FileManager fileManager) {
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
        
        // Simulate user selecting option 1
        System.out.println("1");
        System.out.println();
        
        // Demonstrate adding a task
        demonstrateAddTask(todoList);
        
        System.out.println("\nPress Enter to continue...");
        System.out.println(); // Simulate Enter press
        
        // Show menu again and demonstrate viewing tasks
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
        
        // Simulate user selecting option 2
        System.out.println("2");
        System.out.println();
        
        // Demonstrate viewing tasks
        demonstrateViewTasks(todoList);
        
        System.out.println("\nPress Enter to continue...");
        System.out.println(); // Simulate Enter press
        
        // Add another task to make it more interesting
        Task task2 = todoList.addTask("Complete BTech Assignment", 
                                     "Finish the Java TodoApp project", 
                                     Task.Priority.HIGH, 
                                     LocalDate.now().plusDays(3));
        
        Task task3 = todoList.addTask("Buy groceries", 
                                     "Milk, bread, eggs, vegetables", 
                                     Task.Priority.MEDIUM, 
                                     LocalDate.now().plusDays(1));
        
        // Show menu and demonstrate marking task complete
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
        
        // Simulate user selecting option 3
        System.out.println("3");
        System.out.println();
        
        // Demonstrate marking task complete
        demonstrateMarkComplete(todoList);
        
        System.out.println("\nPress Enter to continue...");
        System.out.println(); // Simulate Enter press
        
        // Show statistics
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
        
        // Simulate user selecting option 6
        System.out.println("6");
        System.out.println();
        
        // Demonstrate statistics
        demonstrateStatistics(todoList);
        
        System.out.println("\nPress Enter to continue...");
        System.out.println(); // Simulate Enter press
        
        // Exit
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
        
        // Simulate user selecting option 8
        System.out.println("8");
        System.out.println();
        
        // Demonstrate exit
        System.out.println("Saving your tasks...");
        fileManager.saveTodoList(todoList);
        System.out.println("\nThank you for using TodoApp! Goodbye!");
    }
    
    private static void demonstrateAddTask(TodoList todoList) {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("        ADD NEW TASK");
        System.out.println("=".repeat(30));
        
        System.out.print("Enter task title: ");
        String title = "Study Java OOP Concepts";
        System.out.println(title);
        
        System.out.print("Enter task description (optional): ");
        String description = "Review encapsulation, inheritance, polymorphism, and abstraction";
        System.out.println(description);
        
        System.out.println("\nSelect priority:");
        System.out.println("1. High");
        System.out.println("2. Medium (default)");
        System.out.println("3. Low");
        System.out.print("Enter choice (1-3, or press Enter for Medium): ");
        System.out.println("1"); // User selects High priority
        
        System.out.print("Enter due date (YYYY-MM-DD, or press Enter to skip): ");
        String dueDateStr = "2024-07-10";
        System.out.println(dueDateStr);
        
        // Actually add the task
        Task newTask = todoList.addTask(title, description, Task.Priority.HIGH, LocalDate.parse(dueDateStr));
        
        System.out.println("\n✓ Task added successfully!");
        System.out.println("Task ID: " + newTask.getId());
        System.out.println("Title: " + newTask.getTitle());
        System.out.println("Priority: " + newTask.getPriority());
    }
    
    private static void demonstrateViewTasks(TodoList todoList) {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("        VIEW TASKS");
        System.out.println("=".repeat(30));
        
        System.out.println("1. View All Tasks");
        System.out.println("2. View Pending Tasks Only");
        System.out.println("3. View Completed Tasks Only");
        System.out.println("4. View by Priority");
        System.out.print("Choose view option (1-4): ");
        System.out.println("1"); // User selects view all
        
        System.out.println("\n=== ALL TASKS ===");
        
        if (todoList.isEmpty()) {
            System.out.println("Your todo list is empty!");
        } else {
            var tasks = todoList.getAllTasks();
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println(tasks.get(i).toString());
                if (i < tasks.size() - 1) {
                    System.out.println("-".repeat(40));
                }
            }
        }
    }
    
    private static void demonstrateMarkComplete(TodoList todoList) {
        System.out.println("\n" + "=".repeat(35));
        System.out.println("    MARK TASK COMPLETE/INCOMPLETE");
        System.out.println("=".repeat(35));
        
        System.out.println("Current tasks:");
        var tasks = todoList.getAllTasks();
        for (Task task : tasks) {
            System.out.println(task.toString());
            System.out.println("-".repeat(40));
        }
        
        System.out.print("\nEnter task ID to toggle completion: ");
        int taskId = tasks.get(0).getId(); // Select first task
        System.out.println(taskId);
        
        Task task = todoList.findTaskById(taskId);
        boolean wasCompleted = task.isCompleted();
        todoList.toggleTaskCompletion(taskId);
        
        String status = wasCompleted ? "incomplete" : "complete";
        System.out.println("✓ Task marked as " + status + "!");
        System.out.println("Task: " + task.getTitle());
    }
    
    private static void demonstrateStatistics(TodoList todoList) {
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
}
