public class Task {
    private final int id;
    private final String title;
    private boolean completed;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public void markDone() { this.completed = true; }

    @Override
    public String toString() {
        return String.format("[%s] #%d %s", completed ? "x" : " ", id, title);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task)) return false;
        return this.id == ((Task) o).id;
    }

    @Override
    public int hashCode() { return Integer.hashCode(id); }
}
