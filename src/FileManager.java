import java.io.*;
import java.nio.file.*;
import java.util.List;

/**
 * FileManager class handles data persistence for the TodoList application
 * This class demonstrates file I/O operations and exception handling
 * It provides methods to save and load tasks from a CSV file
 */
public class FileManager {
    private static final String DEFAULT_FILENAME = "tasks.csv";
    private static final String DATA_DIRECTORY = "data";
    private String filename;
    private Path filePath;
    
    // Constructor with default filename
    public FileManager() {
        this(DEFAULT_FILENAME);
    }
    
    // Constructor with custom filename
    public FileManager(String filename) {
        this.filename = filename;
        setupDataDirectory();
        this.filePath = Paths.get(DATA_DIRECTORY, filename);
    }
    
    /**
     * Create data directory if it doesn't exist
     */
    private void setupDataDirectory() {
        try {
            Path dataDir = Paths.get(DATA_DIRECTORY);
            if (!Files.exists(dataDir)) {
                Files.createDirectories(dataDir);
                System.out.println("Created data directory: " + dataDir.toAbsolutePath());
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not create data directory: " + e.getMessage());
            // Fall back to current directory
            this.filePath = Paths.get(filename);
        }
    }
    
    /**
     * Save TodoList to file
     * @param todoList The TodoList to save
     * @return true if save was successful, false otherwise
     */
    public boolean saveTodoList(TodoList todoList) {
        if (todoList == null) {
            System.err.println("Error: Cannot save null TodoList");
            return false;
        }
        
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            // Write header
            writer.write("# TodoApp Data File - Do not edit manually");
            writer.newLine();
            writer.write("# Format: id,title,description,completed,priority,dueDate,createdDate");
            writer.newLine();
            
            // Write tasks
            List<Task> tasks = todoList.getAllTasks();
            for (Task task : tasks) {
                writer.write(task.toCSV());
                writer.newLine();
            }
            
            System.out.println("Successfully saved " + tasks.size() + " tasks to " + filePath);
            return true;
            
        } catch (IOException e) {
            System.err.println("Error saving tasks to file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Load TodoList from file
     * @return TodoList loaded from file, or empty TodoList if file doesn't exist or error occurs
     */
    public TodoList loadTodoList() {
        TodoList todoList = new TodoList();
        
        if (!Files.exists(filePath)) {
            System.out.println("No existing data file found. Starting with empty todo list.");
            return todoList;
        }
        
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            int lineNumber = 0;
            int tasksLoaded = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                
                // Skip comments and empty lines
                if (line.trim().isEmpty() || line.startsWith("#")) {
                    continue;
                }
                
                try {
                    Task task = Task.fromCSV(line);
                    todoList.addTask(task);
                    tasksLoaded++;
                } catch (Exception e) {
                    System.err.println("Warning: Could not parse line " + lineNumber + ": " + e.getMessage());
                    System.err.println("Skipping line: " + line);
                }
            }
            
            System.out.println("Successfully loaded " + tasksLoaded + " tasks from " + filePath);
            
        } catch (IOException e) {
            System.err.println("Error loading tasks from file: " + e.getMessage());
            System.out.println("Starting with empty todo list.");
        }
        
        return todoList;
    }
    
    /**
     * Check if data file exists
     * @return true if file exists
     */
    public boolean dataFileExists() {
        return Files.exists(filePath);
    }
    
    /**
     * Get the full path of the data file
     * @return Path object representing the data file location
     */
    public Path getFilePath() {
        return filePath;
    }
    
    /**
     * Get file size in bytes
     * @return file size, or -1 if file doesn't exist or error occurs
     */
    public long getFileSize() {
        try {
            return Files.size(filePath);
        } catch (IOException e) {
            return -1;
        }
    }
    
    /**
     * Create a backup of the current data file
     * @return true if backup was successful
     */
    public boolean createBackup() {
        if (!Files.exists(filePath)) {
            System.out.println("No data file to backup.");
            return false;
        }
        
        try {
            String timestamp = java.time.LocalDateTime.now()
                                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String backupFilename = filename.replace(".csv", "_backup_" + timestamp + ".csv");
            Path backupPath = Paths.get(DATA_DIRECTORY, backupFilename);
            
            Files.copy(filePath, backupPath);
            System.out.println("Backup created: " + backupPath);
            return true;
            
        } catch (IOException e) {
            System.err.println("Error creating backup: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete the data file
     * @return true if file was deleted successfully
     */
    public boolean deleteDataFile() {
        try {
            if (Files.exists(filePath)) {
                Files.delete(filePath);
                System.out.println("Data file deleted: " + filePath);
                return true;
            } else {
                System.out.println("No data file to delete.");
                return false;
            }
        } catch (IOException e) {
            System.err.println("Error deleting data file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get information about the data file
     * @return String containing file information
     */
    public String getFileInfo() {
        if (!Files.exists(filePath)) {
            return "Data file does not exist: " + filePath;
        }
        
        try {
            long size = Files.size(filePath);
            java.time.LocalDateTime lastModified = java.time.LocalDateTime.ofInstant(
                Files.getLastModifiedTime(filePath).toInstant(),
                java.time.ZoneId.systemDefault()
            );
            
            return String.format(
                "Data File Information:\n" +
                "  Location: %s\n" +
                "  Size: %d bytes\n" +
                "  Last Modified: %s",
                filePath.toAbsolutePath(),
                size,
                lastModified.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm:ss"))
            );
            
        } catch (IOException e) {
            return "Error reading file information: " + e.getMessage();
        }
    }
    
    /**
     * Export tasks to a different format (for future enhancement)
     * This method demonstrates extensibility
     */
    public boolean exportToText(TodoList todoList, String exportFilename) {
        if (todoList == null || exportFilename == null) {
            return false;
        }
        
        try {
            Path exportPath = Paths.get(DATA_DIRECTORY, exportFilename);
            try (BufferedWriter writer = Files.newBufferedWriter(exportPath)) {
                writer.write("TODO LIST EXPORT");
                writer.newLine();
                writer.write("Generated on: " + java.time.LocalDateTime.now());
                writer.newLine();
                writer.write("=".repeat(50));
                writer.newLine();
                writer.newLine();
                
                writer.write(todoList.toString());
                writer.newLine();
                writer.newLine();
                
                writer.write(todoList.getStatistics());
            }
            
            System.out.println("Tasks exported to: " + exportPath);
            return true;
            
        } catch (IOException e) {
            System.err.println("Error exporting tasks: " + e.getMessage());
            return false;
        }
    }
}
