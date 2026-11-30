package objects.storage;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import objects.model.Task;

public class CsvHandler {
    private final String filePath;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public CsvHandler(String filePath) {
        this.filePath = filePath;
    }

    // Method to save tasks to CSV file
    public void saveTasks(List<Task> tasks) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("id,name,dueDate");
            writer.newLine();

            for (Task task : tasks) {
                writer.write(String.join(",",
                        task.getId(),
                        task.getName(),
                        task.getDueDate().format(DATE_FORMATTER)));
                writer.newLine();
            }
        }
    }

    // Method to load tasks from CSV file
    public List<Task> loadTasks() throws IOException {
        List<Task> tasks = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            return tasks; // Return empty list if file does not exist
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // Skip header

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    Task task = parseCsvLine(line);
                    tasks.add(task);
                } catch (Exception e) {
                    System.err.println("Error parsing CSV line: " + line + " - " + e.getMessage());
                }
                
            }
        }
        return tasks;
    }

    // Splits a CSV String into elements, handling quoted fields and escaped quotes


    private List<String> parseCsvTokens(String line) {
        List<String> tokens = new ArrayList<>();
        StringBuilder currentToken = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    currentToken.append('"'); // Handle escaped quote ""
                    i++;
                } else {
                    inQuotes = !inQuotes; // Toggle quote state
                }
            } else if (c == ',' && !inQuotes) {
                tokens.add(currentToken.toString());
                currentToken.setLength(0); // Clear builder
            } else {
                currentToken.append(c);
            }
        }
        tokens.add(currentToken.toString()); // Add the final token
        return tokens;
    }

    // Parses a CSV line into a Task object
    private Task parseCsvLine(String line) {
        List<String> tokens = parseCsvTokens(line);
        if (tokens.size() < 3) {
            throw new IllegalArgumentException("Invalid CSV row structure.");
        }

        String id = tokens.get(0);
        String name = tokens.get(1);

        LocalDateTime dueDate = LocalDateTime.parse(tokens.get(2), DATE_FORMATTER);

        return new Task(id, name, dueDate);
    }

    
}
