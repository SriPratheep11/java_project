public class Task {
    private int id;
    private String name;
    private Category category;
    private Priority priority;
    private boolean completed;

    public Task(int id, String name, Category category, Priority priority) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.priority = priority;
        this.completed = false;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public Priority getPriority() { return priority; }
    public boolean isCompleted() { return completed; }

    public void markCompleted() { this.completed = true; }

    @Override
    public String toString() {
        return String.format("%d. %s | %s | %s | %s",
                id, name, priority, category, (completed ? "Completed" : "Pending"));
    }
}
