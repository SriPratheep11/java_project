import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class UserManager {
    private Map<String, User> users = new HashMap<>();
    private Scanner sc = new Scanner(System.in);
    private final String FILE_NAME = "users.txt";

    public UserManager() {
        loadUsers(); // Load users at startup
    }

    private void loadUsers() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) file.createNewFile();
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) users.put(parts[0], new User(parts[0], parts[1]));
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading users file: " + e.getMessage());
        }
    }

    private void saveUser(User user) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(user.getUsername() + "," + user.getPassword() + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    public User loginOrRegister() {
        System.out.println("1. New User");
        System.out.println("2. Existing User");
        System.out.print("Choose: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) return registerUser();
        else return existingUser();
    }

    private User registerUser() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        if (users.containsKey(username)) {
            System.out.println("Username already exists. Try login.");
            return existingUser();
        }
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        User newUser = new User(username, password);
        users.put(username, newUser);
        saveUser(newUser);
        System.out.println("New account has been created. Welcome " + username + "!");
        return newUser;
    }

    private User existingUser() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Welcome back, " + username + "!");
            return user;
        } else {
            System.out.println("Invalid credentials. Try again.");
            return loginOrRegister();
        }
    }

    public Map<String, User> getUsers() { return users; }
}
