public class SimpleTest {
    public static void main(String[] args) {
        System.out.println("Hello from SimpleTest!");
        System.out.println("Java is working correctly.");
        
        // Test basic TodoApp components
        Task task = new Task("Test Task", "Test Description");
        System.out.println("Created task: " + task.getTitle());
        
        TodoList todoList = new TodoList();
        todoList.addTask(task);
        System.out.println("Added task to list. Total tasks: " + todoList.getTotalTaskCount());
        
        System.out.println("All components are working!");
    }
}
