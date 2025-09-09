import java.util.ArrayList;

public class User {
    private String username;
    private String password;
    private ArrayList<Task> tasks;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.tasks = new ArrayList<>();
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public ArrayList<Task> getTasks() { return tasks; }
}
