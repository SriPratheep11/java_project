import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserManager userManager = new UserManager();
        User currentUser = userManager.loginOrRegister();
        TaskManager taskManager = new TaskManager(currentUser);

        while (true) {
            showHome(currentUser, taskManager);
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: // Add Task
                    addTask(taskManager, sc);
                    break;
                case 2: // View Pending Tasks
                    taskManager.viewPendingTasks();
                    break;
                case 3: // View Completed Tasks
                    taskManager.viewCompletedTasks();
                    break;
                case 4: // Search Task
                    searchTask(taskManager, sc);
                    break;
                case 5: // Mark Task Completed
                    markTaskCompleted(taskManager, sc);
                    break;
                case 6: // Logout
                    System.out.println("Logging out...");
                    currentUser = userManager.loginOrRegister();
                    taskManager = new TaskManager(currentUser); // reload tasks for new user
                    break;
                case 7: // Exit
                    System.out.println("Exiting program. Bye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Show Home Menu
    private static void showHome(User user, TaskManager manager) {
        System.out.println("\n===== SMART TO-DO LIST =====");
        System.out.println("Welcome " + user.getUsername());
        System.out.println("Total Tasks: " + manager.getTotalTasks() +
                " | Pending: " + manager.getPendingTasks() +
                " | Completed: " + manager.getCompletedCount());
        System.out.println("------------------------------------------");
        System.out.println("1. Add Task");
        System.out.println("2. View Pending Tasks");
        System.out.println("3. View Completed Tasks");
        System.out.println("4. Search Task");
        System.out.println("5. Mark Task as Completed");
        System.out.println("6. Logout");
        System.out.println("7. Exit");
    }

    // Add Task: ID → Category → Name → Priority
    private static void addTask(TaskManager manager, Scanner sc) {
        System.out.print("Enter Task ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Choose Category: 1. WORK 2. PERSONAL 3. SHOPPING 4. STUDY");
        int catChoice = sc.nextInt();
        sc.nextLine();
        Category category = Category.values()[catChoice - 1];

        System.out.print("Enter Task Name: ");
        String name = sc.nextLine();

        System.out.println("Choose Priority: 1. HIGH 2. MEDIUM 3. LOW");
        int priChoice = sc.nextInt();
        sc.nextLine();
        Priority priority = Priority.values()[priChoice - 1];

        manager.addTask(id, name, category, priority);
    }

    // Search Task by Priority
    private static void searchTask(TaskManager manager, Scanner sc) {
        System.out.println("Choose Priority to search: 1. HIGH 2. MEDIUM 3. LOW");
        int priChoice = sc.nextInt();
        sc.nextLine();
        Priority priority = Priority.values()[priChoice - 1];
        manager.searchByPriority(priority);
    }

    // Mark Task Completed
    private static void markTaskCompleted(TaskManager manager, Scanner sc) {
        System.out.print("Enter Task ID to mark completed: ");
        int id = sc.nextInt();
        sc.nextLine();
        manager.markTaskCompleted(id);
    }
}
