import java.time.LocalDate;

/**
 * Simple test class to demonstrate testing concepts
 * This shows how to write basic unit tests without external testing frameworks
 * In professional development, you'd use JUnit or TestNG
 */
public class TodoAppTest {
    
    private static int testsPassed = 0;
    private static int testsTotal = 0;
    
    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("           TODOAPP UNIT TESTS");
        System.out.println("=".repeat(50));
        
        // Run all tests
        testTaskCreation();
        testTaskCompletion();
        testTodoListOperations();
        testFileManagerBasics();
        testSearchFunctionality();
        testPrioritySystem();
        testInputValidation();
        
        // Print results
        System.out.println("\n" + "=".repeat(50));
        System.out.println("TEST RESULTS: " + testsPassed + "/" + testsTotal + " tests passed");
        if (testsPassed == testsTotal) {
            System.out.println("🎉 ALL TESTS PASSED! 🎉");
        } else {
            System.out.println("❌ Some tests failed. Check the output above.");
        }
        System.out.println("=".repeat(50));
    }
    
    /**
     * Test Task creation and basic properties
     */
    private static void testTaskCreation() {
        System.out.println("\n--- Testing Task Creation ---");
        
        // Test 1: Basic task creation
        Task task = new Task("Test Task", "Test Description");
        assertTrue("Task title should be set correctly", 
                  "Test Task".equals(task.getTitle()));
        assertTrue("Task description should be set correctly", 
                  "Test Description".equals(task.getDescription()));
        assertTrue("New task should not be completed", 
                  !task.isCompleted());
        assertTrue("Default priority should be MEDIUM", 
                  task.getPriority() == Task.Priority.MEDIUM);
        
        // Test 2: Task with all parameters
        LocalDate dueDate = LocalDate.now().plusDays(7);
        Task fullTask = new Task("Full Task", "Full Description", 
                                Task.Priority.HIGH, dueDate);
        assertTrue("High priority task should have HIGH priority", 
                  fullTask.getPriority() == Task.Priority.HIGH);
        assertTrue("Due date should be set correctly", 
                  fullTask.getDueDate().equals(dueDate));
        
        // Test 3: Task ID generation
        Task task1 = new Task("Task 1", "Description 1");
        Task task2 = new Task("Task 2", "Description 2");
        assertTrue("Task IDs should be unique and sequential", 
                  task2.getId() > task1.getId());
    }
    
    /**
     * Test task completion functionality
     */
    private static void testTaskCompletion() {
        System.out.println("\n--- Testing Task Completion ---");
        
        Task task = new Task("Completion Test", "Test completion");
        
        // Test initial state
        assertTrue("New task should not be completed", !task.isCompleted());
        
        // Test toggle completion
        task.toggleCompletion();
        assertTrue("Task should be completed after toggle", task.isCompleted());
        
        task.toggleCompletion();
        assertTrue("Task should be incomplete after second toggle", !task.isCompleted());
        
        // Test direct completion methods
        task.markCompleted();
        assertTrue("Task should be completed after markCompleted()", task.isCompleted());
        
        task.markIncomplete();
        assertTrue("Task should be incomplete after markIncomplete()", !task.isCompleted());
    }
    
    /**
     * Test TodoList operations
     */
    private static void testTodoListOperations() {
        System.out.println("\n--- Testing TodoList Operations ---");
        
        TodoList todoList = new TodoList();
        
        // Test empty list
        assertTrue("New TodoList should be empty", todoList.isEmpty());
        assertTrue("Empty list should have 0 tasks", todoList.getTotalTaskCount() == 0);
        
        // Test adding tasks
        Task task1 = todoList.addTask("Task 1", "Description 1");
        Task task2 = todoList.addTask("Task 2", "Description 2", Task.Priority.HIGH, null);
        
        assertTrue("TodoList should have 2 tasks", todoList.getTotalTaskCount() == 2);
        assertTrue("TodoList should not be empty", !todoList.isEmpty());
        
        // Test finding tasks
        Task foundTask = todoList.findTaskById(task1.getId());
        assertTrue("Should find task by ID", foundTask != null && foundTask.equals(task1));
        
        // Test completion tracking
        task1.markCompleted();
        assertTrue("Should have 1 completed task", todoList.getCompletedTaskCount() == 1);
        assertTrue("Should have 1 pending task", todoList.getPendingTaskCount() == 1);
        
        // Test removal
        boolean removed = todoList.removeTask(task1.getId());
        assertTrue("Should successfully remove task", removed);
        assertTrue("Should have 1 task after removal", todoList.getTotalTaskCount() == 1);
    }
    
    /**
     * Test basic FileManager functionality
     */
    private static void testFileManagerBasics() {
        System.out.println("\n--- Testing FileManager Basics ---");
        
        FileManager fileManager = new FileManager("test_tasks.csv");
        TodoList todoList = new TodoList();
        
        // Add some test tasks
        todoList.addTask("Test Task 1", "Description 1");
        todoList.addTask("Test Task 2", "Description 2", Task.Priority.HIGH, LocalDate.now());
        
        // Test saving
        boolean saved = fileManager.saveTodoList(todoList);
        assertTrue("Should successfully save TodoList", saved);
        
        // Test loading
        TodoList loadedList = fileManager.loadTodoList();
        assertTrue("Loaded list should have same number of tasks", 
                  loadedList.getTotalTaskCount() == todoList.getTotalTaskCount());
        
        // Test file existence
        assertTrue("Data file should exist after save", fileManager.dataFileExists());
        
        // Clean up test file
        fileManager.deleteDataFile();
    }
    
    /**
     * Test search functionality
     */
    private static void testSearchFunctionality() {
        System.out.println("\n--- Testing Search Functionality ---");
        
        TodoList todoList = new TodoList();
        todoList.addTask("Buy groceries", "Milk, bread, eggs");
        todoList.addTask("Study Java", "Complete OOP chapter");
        todoList.addTask("Exercise", "30 minutes jogging");
        
        // Test title search
        var results = todoList.searchTasks("Java");
        assertTrue("Should find 1 task with 'Java'", results.size() == 1);
        assertTrue("Found task should contain 'Java'", 
                  results.get(0).getTitle().contains("Java"));
        
        // Test description search
        results = todoList.searchTasks("eggs");
        assertTrue("Should find 1 task with 'eggs' in description", results.size() == 1);
        
        // Test case insensitive search
        results = todoList.searchTasks("EXERCISE");
        assertTrue("Search should be case insensitive", results.size() == 1);
        
        // Test no results
        results = todoList.searchTasks("nonexistent");
        assertTrue("Should return empty list for non-matching search", results.isEmpty());
    }
    
    /**
     * Test priority system
     */
    private static void testPrioritySystem() {
        System.out.println("\n--- Testing Priority System ---");
        
        TodoList todoList = new TodoList();
        todoList.addTask("High Priority", "Important task", Task.Priority.HIGH, null);
        todoList.addTask("Medium Priority", "Normal task", Task.Priority.MEDIUM, null);
        todoList.addTask("Low Priority", "Can wait", Task.Priority.LOW, null);
        
        // Test priority filtering
        var highTasks = todoList.getTasksByPriority(Task.Priority.HIGH);
        var mediumTasks = todoList.getTasksByPriority(Task.Priority.MEDIUM);
        var lowTasks = todoList.getTasksByPriority(Task.Priority.LOW);
        
        assertTrue("Should have 1 high priority task", highTasks.size() == 1);
        assertTrue("Should have 1 medium priority task", mediumTasks.size() == 1);
        assertTrue("Should have 1 low priority task", lowTasks.size() == 1);
        
        // Test priority sorting
        var sortedTasks = todoList.getTasksSortedByPriority();
        assertTrue("First task should be HIGH priority", 
                  sortedTasks.get(0).getPriority() == Task.Priority.HIGH);
        assertTrue("Last task should be LOW priority", 
                  sortedTasks.get(2).getPriority() == Task.Priority.LOW);
    }
    
    /**
     * Test input validation
     */
    private static void testInputValidation() {
        System.out.println("\n--- Testing Input Validation ---");
        
        Task task = new Task("Original Title", "Original Description");
        
        // Test title validation
        String originalTitle = task.getTitle();
        task.setTitle("");  // Empty string
        assertTrue("Title should not change with empty string", 
                  task.getTitle().equals(originalTitle));
        
        task.setTitle("   ");  // Whitespace only
        assertTrue("Title should not change with whitespace only", 
                  task.getTitle().equals(originalTitle));
        
        task.setTitle("  New Title  ");  // Valid with whitespace
        assertTrue("Title should be trimmed", task.getTitle().equals("New Title"));
        
        // Test null handling
        task.setDescription(null);
        assertTrue("Description should handle null gracefully", 
                  task.getDescription() != null);
        
        // Test priority validation
        task.setPriority(null);
        assertTrue("Priority should default to MEDIUM when null", 
                  task.getPriority() == Task.Priority.MEDIUM);
    }
    
    /**
     * Simple assertion method for testing
     */
    private static void assertTrue(String message, boolean condition) {
        testsTotal++;
        if (condition) {
            testsPassed++;
            System.out.println("✓ PASS: " + message);
        } else {
            System.out.println("✗ FAIL: " + message);
        }
    }
}
