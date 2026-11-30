package objects.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;


public class Task {
    private final String id;
    private String name;
    private LocalDateTime dueDate;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    // Constructor for new Task

    public Task(String name, LocalDateTime dueDate) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.dueDate = dueDate;
    }

    // Constructor for existing Task

    public Task(String id, String name, LocalDateTime dueDate) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be null or empty");
        }
        if (dueDate == null) {
            throw new IllegalArgumentException("Task due date cannot be null");
        }

        this.id = id;
        this.name = name;
        this.dueDate = dueDate;
    }


    // Method to determine if the task is urgent
    public boolean isUrgent() {
        LocalDateTime now = LocalDateTime.now();

        LocalDateTime urgentThreshold = dueDate.minusHours(36);
        return now.isAfter(urgentThreshold) && now.isBefore(dueDate);
    }

    // Getters and Setters

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be null or empty");
        }
        this.name = name.trim();
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        if (dueDate == null) {
            throw new IllegalArgumentException("Task due date cannot be null");
        }
        this.dueDate = dueDate;
    }

    // Serialization methods

    private String formatDateTime(LocalDateTime dateTime) {
        return dateTime == null ? "NULL" : dateTime.format(DATE_FORMATTER);
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "NULL";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    public String toCsvLine() {
        return String.join(",", escapeCsv(id), escapeCsv(name), formatDateTime(dueDate));
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Due: %s | Urgent: %s", 
            id,
            name,
            dueDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
            isUrgent());
    }
}
