
import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;

/**
 * TodoList class manages a collection of Task objects.
 *
 * Demonstrates:
 * - Composition (Has-A relationship)
 * - Encapsulation
 * - Collection Framework
 * - Java Streams and Lambda Expressions
 * - CRUD Operations
 * - Sorting and Filtering
 */
public class TodoList {

    private final List<Task> tasks;

    // Constructor
    public TodoList() {
        this.tasks = new ArrayList<>();
    }

    // ==================== ADD TASK ====================

    /**
     * Add an existing task to the list.
     */
    public boolean addTask(Task task) {
        if (task == null) {
            return false;
        }

        tasks.add(task);
        return true;
    }

    /**
     * Create and add a task using title and description.
     */
    public Task addTask(String title, String description) {
        Task task = new Task(title, description);
        tasks.add(task);
        return task;
    }

    /**
     * Create and add a task with priority and due date.
     */
    public Task addTask(
            String title,
            String description,
            Task.Priority priority,
            LocalDate dueDate) {

        Task task = new Task(title, description, priority, dueDate);
        tasks.add(task);
        return task;
    }

    // ==================== REMOVE TASK ====================

    /**
     * Remove a task using its unique ID.
     */
    public boolean removeTask(int taskId) {
        return tasks.removeIf(task -> task.getId() == taskId);
    }

    /**
     * Remove all completed tasks.
     */
    public int removeCompletedTasks() {
        int initialSize = tasks.size();

        tasks.removeIf(Task::isCompleted);

        return initialSize - tasks.size();
    }

    /**
     * Remove all tasks from the list.
     */
    public void clearAllTasks() {
        tasks.clear();
    }

    // ==================== SEARCH TASK ====================

    /**
     * Find a task using its ID.
     */
    public Task findTaskById(int taskId) {
        return tasks.stream()
                .filter(task -> task.getId() == taskId)
                .findFirst()
                .orElse(null);
    }

    /**
     * Search tasks by title or description.
     */
    public List<Task> searchTasks(String searchTerm) {

        if (searchTerm == null || searchTerm.isBlank()) {
            return new ArrayList<>();
        }

        String keyword = searchTerm.trim().toLowerCase();

        return tasks.stream()
                .filter(task ->
                        task.getTitle().toLowerCase().contains(keyword) ||
                        (task.getDescription() != null &&
                         task.getDescription().toLowerCase().contains(keyword)))
                .collect(Collectors.toList());
    }

    // ==================== UPDATE TASK ====================

    /**
     * Toggle completion status of a task.
     */
    public boolean toggleTaskCompletion(int taskId) {

        Task task = findTaskById(taskId);

        if (task == null) {
            return false;
        }

        task.toggleCompletion();
        return true;
    }

    // ==================== GET TASKS ====================

    /**
     * Get all tasks.
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    /**
     * Get completed tasks.
     */
    public List<Task> getCompletedTasks() {
        return tasks.stream()
                .filter(Task::isCompleted)
                .collect(Collectors.toList());
    }

    /**
     * Get pending tasks.
     */
    public List<Task> getPendingTasks() {
        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .collect(Collectors.toList());
    }

    /**
     * Get tasks based on priority.
     */
    public List<Task> getTasksByPriority(Task.Priority priority) {

        if (priority == null) {
            return new ArrayList<>();
        }

        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }

    /**
     * Get overdue tasks.
     */
    public List<Task> getOverdueTasks() {
        LocalDate today = LocalDate.now();

        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .filter(task -> task.getDueDate() != null)
                .filter(task -> task.getDueDate().isBefore(today))
                .collect(Collectors.toList());
    }

    /**
     * Get tasks due today.
     */
    public List<Task> getTasksDueToday() {
        LocalDate today = LocalDate.now();

        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .filter(task -> today.equals(task.getDueDate()))
                .collect(Collectors.toList());
    }

    // ==================== SORTING ====================

    /**
     * Sort tasks by priority (High -> Medium -> Low).
     */
    public List<Task> getTasksSortedByPriority() {

        Map<Task.Priority, Integer> priorityOrder = Map.of(
                Task.Priority.HIGH, 1,
                Task.Priority.MEDIUM, 2,
                Task.Priority.LOW, 3
        );

        return tasks.stream()
                .sorted(Comparator.comparingInt(
                        task -> priorityOrder.getOrDefault(
                                task.getPriority(), Integer.MAX_VALUE)))
                .collect(Collectors.toList());
    }

    /**
     * Sort tasks by creation date (newest first).
     */
    public List<Task> getTasksSortedByDate() {
        return tasks.stream()
                .sorted(Comparator.comparing(
                        Task::getCreatedDate,
                        Comparator.reverseOrder()))
                .collect(Collectors.toList());
    }

    /**
     * Sort tasks alphabetically by title.
     */
    public List<Task> getTasksSortedByTitle() {
        return tasks.stream()
                .sorted(Comparator.comparing(
                        Task::getTitle,
                        String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    // ==================== STATISTICS ====================

    public int getTotalTaskCount() {
        return tasks.size();
    }

    public int getCompletedTaskCount() {
        return (int) tasks.stream()
                .filter(Task::isCompleted)
                .count();
    }

    public int getPendingTaskCount() {
        return getTotalTaskCount() - getCompletedTaskCount();
    }

    public int getOverdueTaskCount() {
        return getOverdueTasks().size();
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    /**
     * Calculate task completion percentage.
     */
    public double getCompletionRate() {

        if (tasks.isEmpty()) {
            return 0.0;
        }

        return (double) getCompletedTaskCount()
                / getTotalTaskCount() * 100;
    }

    /**
     * Generate detailed task statistics.
     */
    public String getStatistics() {

        if (tasks.isEmpty()) {
            return "\n========== TASK STATISTICS ==========\n" +
                   "No tasks available.\n" +
                   "=====================================";
        }

        return String.format(
                "\n========== TASK STATISTICS ==========\n" +
                "Total Tasks       : %d\n" +
                "Completed Tasks   : %d\n" +
                "Pending Tasks     : %d\n" +
                "Overdue Tasks     : %d\n" +
                "Completion Rate   : %.1f%%\n" +
                "=====================================",
                getTotalTaskCount(),
                getCompletedTaskCount(),
                getPendingTaskCount(),
                getOverdueTaskCount(),
                getCompletionRate()
        );
    }

    // ==================== DISPLAY ====================

    /**
     * Display all tasks in a formatted manner.
     */
    @Override
    public String toString() {

        if (tasks.isEmpty()) {
            return "\n========== YOUR TODO LIST ==========\n" +
                   "Your todo list is currently empty.\n" +
                   "====================================";
        }

        StringBuilder sb = new StringBuilder();

        sb.append("\n========== YOUR TODO LIST ==========\n");

        for (int i = 0; i < tasks.size(); i++) {

            sb.append("\nTask #")
              .append(i + 1)
              .append("\n");

            sb.append(tasks.get(i));

            sb.append("\n-----------------------------------");
        }

        sb.append("\nTotal Tasks: ")
          .append(getTotalTaskCount());

        sb.append("\n====================================");

        return sb.toString();
    }
}
