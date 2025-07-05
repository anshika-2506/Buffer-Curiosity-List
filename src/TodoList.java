import java.util.*;
import java.util.stream.Collectors;

/**
 * TodoList class manages a collection of Task objects
 * This class demonstrates composition (has-a relationship) and collection management
 * It provides methods to perform CRUD operations on tasks
 */
public class TodoList {
    // Private field - using ArrayList to store tasks
    private List<Task> tasks;
    
    // Constructor
    public TodoList() {
        this.tasks = new ArrayList<>();
    }
    
    /**
     * Add a new task to the list
     * @param task The task to add
     * @return true if task was added successfully
     */
    public boolean addTask(Task task) {
        if (task != null) {
            tasks.add(task);
            return true;
        }
        return false;
    }
    
    /**
     * Create and add a new task with title and description
     * @param title Task title
     * @param description Task description
     * @return The created task
     */
    public Task addTask(String title, String description) {
        Task task = new Task(title, description);
        tasks.add(task);
        return task;
    }
    
    /**
     * Create and add a new task with all parameters
     * @param title Task title
     * @param description Task description
     * @param priority Task priority
     * @param dueDate Task due date
     * @return The created task
     */
    public Task addTask(String title, String description, Task.Priority priority, java.time.LocalDate dueDate) {
        Task task = new Task(title, description, priority, dueDate);
        tasks.add(task);
        return task;
    }
    
    /**
     * Remove a task by ID
     * @param taskId The ID of the task to remove
     * @return true if task was found and removed
     */
    public boolean removeTask(int taskId) {
        return tasks.removeIf(task -> task.getId() == taskId);
    }
    
    /**
     * Find a task by ID
     * @param taskId The ID of the task to find
     * @return The task if found, null otherwise
     */
    public Task findTaskById(int taskId) {
        return tasks.stream()
                   .filter(task -> task.getId() == taskId)
                   .findFirst()
                   .orElse(null);
    }
    
    /**
     * Toggle completion status of a task
     * @param taskId The ID of the task to toggle
     * @return true if task was found and toggled
     */
    public boolean toggleTaskCompletion(int taskId) {
        Task task = findTaskById(taskId);
        if (task != null) {
            task.toggleCompletion();
            return true;
        }
        return false;
    }
    
    /**
     * Get all tasks
     * @return List of all tasks (defensive copy)
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks); // Return defensive copy
    }
    
    /**
     * Get completed tasks only
     * @return List of completed tasks
     */
    public List<Task> getCompletedTasks() {
        return tasks.stream()
                   .filter(Task::isCompleted)
                   .collect(Collectors.toList());
    }
    
    /**
     * Get pending (incomplete) tasks only
     * @return List of pending tasks
     */
    public List<Task> getPendingTasks() {
        return tasks.stream()
                   .filter(task -> !task.isCompleted())
                   .collect(Collectors.toList());
    }
    
    /**
     * Get tasks by priority
     * @param priority The priority to filter by
     * @return List of tasks with specified priority
     */
    public List<Task> getTasksByPriority(Task.Priority priority) {
        return tasks.stream()
                   .filter(task -> task.getPriority() == priority)
                   .collect(Collectors.toList());
    }
    
    /**
     * Search tasks by title or description
     * @param searchTerm The term to search for
     * @return List of tasks matching the search term
     */
    public List<Task> searchTasks(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String lowerSearchTerm = searchTerm.toLowerCase().trim();
        return tasks.stream()
                   .filter(task -> 
                       task.getTitle().toLowerCase().contains(lowerSearchTerm) ||
                       (task.getDescription() != null && 
                        task.getDescription().toLowerCase().contains(lowerSearchTerm)))
                   .collect(Collectors.toList());
    }
    
    /**
     * Get total number of tasks
     * @return Total task count
     */
    public int getTotalTaskCount() {
        return tasks.size();
    }
    
    /**
     * Get number of completed tasks
     * @return Completed task count
     */
    public int getCompletedTaskCount() {
        return (int) tasks.stream().filter(Task::isCompleted).count();
    }
    
    /**
     * Get number of pending tasks
     * @return Pending task count
     */
    public int getPendingTaskCount() {
        return getTotalTaskCount() - getCompletedTaskCount();
    }
    
    /**
     * Check if the todo list is empty
     * @return true if no tasks exist
     */
    public boolean isEmpty() {
        return tasks.isEmpty();
    }
    
    /**
     * Clear all tasks
     */
    public void clearAllTasks() {
        tasks.clear();
    }
    
    /**
     * Remove all completed tasks
     * @return Number of tasks removed
     */
    public int removeCompletedTasks() {
        int initialSize = tasks.size();
        tasks.removeIf(Task::isCompleted);
        return initialSize - tasks.size();
    }
    
    /**
     * Get tasks sorted by priority (High -> Medium -> Low)
     * @return List of tasks sorted by priority
     */
    public List<Task> getTasksSortedByPriority() {
        return tasks.stream()
                   .sorted((t1, t2) -> {
                       // Custom comparator for priority
                       Map<Task.Priority, Integer> priorityOrder = Map.of(
                           Task.Priority.HIGH, 1,
                           Task.Priority.MEDIUM, 2,
                           Task.Priority.LOW, 3
                       );
                       return priorityOrder.get(t1.getPriority())
                                         .compareTo(priorityOrder.get(t2.getPriority()));
                   })
                   .collect(Collectors.toList());
    }
    
    /**
     * Get tasks sorted by creation date (newest first)
     * @return List of tasks sorted by creation date
     */
    public List<Task> getTasksSortedByDate() {
        return tasks.stream()
                   .sorted((t1, t2) -> t2.getCreatedDate().compareTo(t1.getCreatedDate()))
                   .collect(Collectors.toList());
    }
    
    /**
     * Get summary statistics
     * @return String containing task statistics
     */
    public String getStatistics() {
        int total = getTotalTaskCount();
        int completed = getCompletedTaskCount();
        int pending = getPendingTaskCount();
        
        if (total == 0) {
            return "No tasks in your todo list.";
        }
        
        double completionRate = (double) completed / total * 100;
        
        return String.format(
            "Task Statistics:\n" +
            "  Total Tasks: %d\n" +
            "  Completed: %d\n" +
            "  Pending: %d\n" +
            "  Completion Rate: %.1f%%",
            total, completed, pending, completionRate
        );
    }
    
    @Override
    public String toString() {
        if (tasks.isEmpty()) {
            return "Your todo list is empty.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== YOUR TODO LIST ===\n");
        
        for (int i = 0; i < tasks.size(); i++) {
            sb.append(tasks.get(i).toString());
            if (i < tasks.size() - 1) {
                sb.append("\n\n");
            }
        }
        
        return sb.toString();
    }
}
