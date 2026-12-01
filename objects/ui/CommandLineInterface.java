package objects.ui;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import objects.model.Task;
import objects.storage.CsvHandler;


// Basic command line interface for interacting with the task list

public class CommandLineInterface {
    private final CsvHandler storage;
    private final List<Task> tasks;

    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public CommandLineInterface(String csvFilePath) throws IOException {
        this.storage = new CsvHandler(csvFilePath);
        this.tasks = storage.loadTasks();
    }

    // Prints the main menu options to the console
    private void printMenu() {
        IO.println("\n========================");
        IO.println("1. View Task List");
        IO.println("2. Add New Task");
        IO.println("3. Run Blocker Check");
        IO.println("4. Save and Exit");
        IO.print("Select an option (1-4): ");
    }

    // views tasks in the list
    private void viewTasks() {
        IO.println("\n--- Task List ---");
        if (tasks.isEmpty()) {
            IO.println("No tasks found.");
        } else {
            for (Task task : tasks) {
                IO.println(task.toString());
            }
        }
    }

    // Adds a new task to the list
    private void addTask() {
        IO.println("\n--- Add New Task ---");
        IO.print("Enter task name: ");
        String name = IO.readln().trim();

        if (name.isEmpty()) {
            IO.println("Task name cannot be empty.");
            return;
        }
        
        IO.print("Enter task due date (format: yyyy-MM-dd HH:mm): ");
        String dueDateStr = IO.readln().trim();

        try {
            LocalDateTime dueDate = LocalDateTime.parse(dueDateStr, INPUT_FORMATTER);
            Task task = new Task(name, dueDate);
            tasks.add(task);
            IO.println("Task added successfully.");
        } catch (DateTimeParseException e) {
            IO.println("Invalid date format. Please use yyyy-MM-dd HH:mm.");
        }
    }

    // Checks for urgent tasks
    private void runBlockerCheck() {
        IO.println("\nRunning Blocker Check...");
        boolean urgentFound = false;

        for (Task task : tasks) {
            if (task.isUrgent()) {
                IO.println("URGENT TASK DETECTED: \"" + task.getName() + "\" is due soon!");
                urgentFound = true;
            }
        }
        if (urgentFound) {
            IO.println("System status: Gaming Applications Locked");
            triggerProcessBlocker();
        } else {
            IO.println("System status: You're in the clear, Have fun!");
        }
    }

    // Executes the bash script to kill gaming applications
    private void triggerProcessBlocker() {
        File scriptFile = new File("blocker.bat");
        if (!scriptFile.exists()) {
            IO.println("Warning: blocker.bat script was not found in the root directory.");
            return;
        }

        try {
            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "blocker.bat");
            pb.inheritIO(); // Streams standard output and error directly to the console
            Process process = pb.start();
            int exitCode = process.waitFor();

            if (exitCode == 0) {
                IO.println("Process blocker completed successfully.");
            } else {
                IO.println("Process blocker finished with exit code: " + exitCode);
            }
        } catch (IOException | InterruptedException e) {
            IO.println("Error executing blocker.bat: " + e.getMessage());
        }
    }

    // Safely exits the application and saves tasks to csv
    private void saveAndExit() {
        try {
            storage.saveTasks(tasks);
            IO.println("Tasks saved successfully to tasks.csv. Goodbye!");
            
        } catch (Exception e) {
            IO.println("Error: Could not save tasks to CSV: " + e.getMessage());
        }
    }

    // Interactive loop for the command line interface

    public void run() {
        IO.println("You have " + tasks.size() + " tasks loaded.");
        boolean running = true;

        while (running) {
            printMenu();
            String choice = IO.readln().trim();

            switch (choice) {
                case "1":
                    viewTasks();
                    break;
                case "2":
                    addTask();
                    break;
                case "3":
                    runBlockerCheck();
                    break;
                case "4":
                    saveAndExit();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 4.");
            }
        
        }

    }

    // Main method to start the command line interface
    public static void main(String[] args) {
        try {
            CommandLineInterface cli = new CommandLineInterface("tasks.csv");
            cli.run();
        } catch (IOException e) {
            IO.println("Fatal: Failed to initialize storage file: " + e.getMessage());
        }
    }
}
