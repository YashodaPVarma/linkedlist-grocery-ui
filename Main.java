import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final SinglyLinkedList<Task> tasks = new SinglyLinkedList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        System.out.println("LinkedList To-Do (custom implementation)");
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> addTask();
                case "2" -> removeByIndex();
                case "3" -> removeByTitle();
                case "4" -> markDoneById();
                case "5" -> listTasks();
                case "6" -> reverseTasks();
                case "0" -> {
                    System.out.println("Bye!"); return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1) Add task");
        System.out.println("2) Remove task by index");
        System.out.println("3) Remove task by title");
        System.out.println("4) Mark task done by id");
        System.out.println("5) List tasks");
        System.out.println("6) Reverse tasks");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private static void addTask() {
        System.out.print("Task title: ");
        String title = sc.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }
        Task t = new Task(nextId++, title);
        tasks.addLast(t);
        System.out.println("Added: " + t);
    }

    private static void removeByIndex() {
        try {
            System.out.print("Index (0-based): ");
            int idx = Integer.parseInt(sc.nextLine().trim());
            Task removed = tasks.removeAt(idx);
            System.out.println("Removed: " + removed);
        } catch (NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeByTitle() {
        System.out.print("Title to remove (first match): ");
        String title = sc.nextLine().trim();
        boolean ok = tasks.removeFirstMatch(t -> t.getTitle().equalsIgnoreCase(title));
        System.out.println(ok ? "Removed first match." : "No task with that title.");
    }

    private static void markDoneById() {
        System.out.print("Task id: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            Task t = tasks.findFirst(x -> x.getId() == id);
            if (t != null) {
                t.markDone();
                System.out.println("Marked done: " + t);
            } else {
                System.out.println("No task with that id.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid id.");
        }
    }

    private static void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        int i = 0;
        for (Task t : tasks.toArrayList()) {
            System.out.printf("%d) %s%n", i++, t);
        }
    }

    private static void reverseTasks() {
        tasks.reverse();
        System.out.println("Reversed. Current order:");
        listTasks();
    }
}
