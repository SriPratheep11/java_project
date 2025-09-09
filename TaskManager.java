import java.io.*;
import java.util.*;

public class TaskManager {
    private User user;
    private final String FILE_NAME = "tasks.txt";

    public TaskManager(User user) {
        this.user = user;
        loadTasks(); // Load tasks from file for this user
    }

    private void loadTasks() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) file.createNewFile();
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6 && parts[0].equals(user.getUsername())) {
                    int id = Integer.parseInt(parts[1]);
                    Category category = Category.valueOf(parts[2]);
                    String name = parts[3];
                    Priority priority = Priority.valueOf(parts[4]);
                    boolean completed = Boolean.parseBoolean(parts[5]);
                    Task t = new Task(id, name, category, priority);
                    if (completed) t.markCompleted();
                    user.getTasks().add(t);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading tasks file: " + e.getMessage());
        }
    }

    private void saveTasks() {
        try {
            // Rewrite all tasks for all users
            List<String> allLines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 0 && !parts[0].equals(user.getUsername())) {
                    allLines.add(line); // keep tasks of other users
                }
            }
            br.close();

            // Add current user's tasks
            for (Task t : user.getTasks()) {
                allLines.add(user.getUsername() + "," + t.getId() + "," + t.getCategory() + "," +
                        t.getName() + "," + t.getPriority() + "," + t.isCompleted());
            }

            // Rewrite file
            FileWriter fw = new FileWriter(FILE_NAME);
            for (String l : allLines) fw.write(l + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public void addTask(int id, String name, Category category, Priority priority) {
        Task newTask = new Task(id, name, category, priority);

        // insert by priority (pending tasks)
        ArrayList<Task> tasks = user.getTasks();
        int index = 0;
        for (; index < tasks.size(); index++) {
            Task t = tasks.get(index);
            if (!t.isCompleted() && priority.compareTo(t.getPriority()) < 0) break;
        }
        tasks.add(index, newTask);
        saveTasks();
        System.out.println("Task added successfully!");
    }

    public void markTaskCompleted(int id) {
        for (Task t : user.getTasks()) {
            if (t.getId() == id) {
                t.markCompleted();
                System.out.println("Task marked as completed!");
                saveTasks();
                return;
            }
        }
        System.out.println("Task ID not found.");
    }

    public void viewPendingTasks() {
        System.out.println("\n--- Pending Tasks ---");
        for (Task t : user.getTasks()) if (!t.isCompleted()) System.out.println(t);
    }

    public void viewCompletedTasks() {
        System.out.println("\n--- Completed Tasks ---");
        for (Task t : user.getTasks()) if (t.isCompleted()) System.out.println(t);
    }

    public void viewAllTasks() {
        System.out.println("\n--- All Tasks ---");
        for (Task t : user.getTasks()) System.out.println(t);
    }

    public void searchByPriority(Priority p) {
        System.out.println("\n--- Search Tasks by Priority: " + p + " ---");
        for (Task t : user.getTasks()) if (t.getPriority() == p) System.out.println(t);
    }

    public int getTotalTasks() { return user.getTasks().size(); }
    public int getPendingTasks() {
        int count = 0;
        for (Task t : user.getTasks()) if (!t.isCompleted()) count++;
        return count;
    }
    public int getCompletedCount() { return getTotalTasks() - getPendingTasks(); }
}
