import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Task class represents a single to-do item
 * This class demonstrates encapsulation - one of the core OOP principles
 * All fields are private and accessed through public methods (getters/setters)
 */
public class Task {
    // Private fields - encapsulation principle
    private static int nextId = 1; // Static field to auto-generate unique IDs
    private int id;
    private String title;
    private String description;
    private boolean isCompleted;
    private Priority priority;
    private LocalDate dueDate;
    private LocalDate createdDate;
    
    // Enum for task priorities - demonstrates good design practices
    public enum Priority {
        LOW("Low"), MEDIUM("Medium"), HIGH("High");
        
        private String displayName;
        
        Priority(String displayName) {
            this.displayName = displayName;
        }
        
        @Override
        public String toString() {
            return displayName;
        }
    }
    
    // Constructor - demonstrates constructor overloading
    public Task(String title, String description) {
        this(title, description, Priority.MEDIUM, null);
    }
    
    public Task(String title, String description, Priority priority, LocalDate dueDate) {
        this.id = nextId++;
        this.title = title;
        this.description = description;
        this.isCompleted = false;
        this.priority = priority;
        this.dueDate = dueDate;
        this.createdDate = LocalDate.now();
    }
    
    // Getter methods - provide controlled access to private fields
    public int getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public boolean isCompleted() {
        return isCompleted;
    }
    
    public Priority getPriority() {
        return priority;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public LocalDate getCreatedDate() {
        return createdDate;
    }
    
    // Setter methods - provide controlled modification of private fields
    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title.trim();
        }
    }
    
    public void setDescription(String description) {
        this.description = description != null ? description.trim() : "";
    }
    
    public void setPriority(Priority priority) {
        this.priority = priority != null ? priority : Priority.MEDIUM;
    }
    
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    // Method to toggle completion status
    public void toggleCompletion() {
        this.isCompleted = !this.isCompleted;
    }
    
    // Method to mark task as completed
    public void markCompleted() {
        this.isCompleted = true;
    }
    
    // Method to mark task as incomplete
    public void markIncomplete() {
        this.isCompleted = false;
    }
    
    // Override toString method for better display
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("[%s] %d. %s", 
                  isCompleted ? "✓" : " ", id, title));
        
        if (description != null && !description.isEmpty()) {
            sb.append("\n    Description: ").append(description);
        }
        
        sb.append("\n    Priority: ").append(priority);
        
        if (dueDate != null) {
            sb.append("\n    Due Date: ").append(dueDate.format(DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        }
        
        sb.append("\n    Created: ").append(createdDate.format(DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        
        return sb.toString();
    }
    
    // Method to convert task to CSV format for file storage
    public String toCSV() {
        return String.format("%d,%s,%s,%b,%s,%s,%s",
                id, 
                escapeCSV(title), 
                escapeCSV(description), 
                isCompleted,
                priority.name(),
                dueDate != null ? dueDate.toString() : "",
                createdDate.toString());
    }
    
    // Helper method to escape CSV special characters
    private String escapeCSV(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
    
    // Static method to create Task from CSV string
    public static Task fromCSV(String csvLine) {
        String[] parts = parseCSVLine(csvLine);
        if (parts.length < 7) {
            throw new IllegalArgumentException("Invalid CSV format for Task");
        }
        
        int id = Integer.parseInt(parts[0]);
        String title = parts[1];
        String description = parts[2];
        boolean isCompleted = Boolean.parseBoolean(parts[3]);
        Priority priority = Priority.valueOf(parts[4]);
        LocalDate dueDate = parts[5].isEmpty() ? null : LocalDate.parse(parts[5]);
        LocalDate createdDate = LocalDate.parse(parts[6]);
        
        Task task = new Task(title, description, priority, dueDate);
        task.id = id; // Set the ID from file
        task.isCompleted = isCompleted;
        task.createdDate = createdDate;
        
        // Update nextId to avoid conflicts
        if (id >= nextId) {
            nextId = id + 1;
        }
        
        return task;
    }
    
    // Helper method to parse CSV line properly handling quoted fields
    private static String[] parseCSVLine(String csvLine) {
        // Simple CSV parser - in production, you'd use a library like OpenCSV
        return csvLine.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
    }
}
