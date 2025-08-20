import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class TodoUI extends JFrame {
    private final SinglyLinkedList<Task> tasks = new SinglyLinkedList<>();
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> list = new JList<>(listModel);
    private int nextId = 1;

    public TodoUI() {
        super("LinkedList To-Do (Custom)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 420);
        setLocationRelativeTo(null);

        // ---- Center: the task list ----
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(list);

        // ---- Top: Add panel ----
        JTextField input = new JTextField();
        JButton addBtn = new JButton("Add");
        JPanel addPanel = new JPanel(new BorderLayout(8, 8));
        addPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        addPanel.add(new JLabel("Task:"), BorderLayout.WEST);
        addPanel.add(input, BorderLayout.CENTER);
        addPanel.add(addBtn, BorderLayout.EAST);

        // ---- Bottom: action buttons ----
        JButton removeBtn = new JButton("Remove Selected");
        JButton doneBtn   = new JButton("Mark Done");
        JButton reverseBtn= new JButton("Reverse Order");
        JPanel actionBar  = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        actionBar.add(reverseBtn);
        actionBar.add(doneBtn);
        actionBar.add(removeBtn);

        // ---- Layout ----
        setLayout(new BorderLayout());
        add(addPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(actionBar, BorderLayout.SOUTH);

        // ---- Actions ----
        addBtn.addActionListener((ActionEvent e) -> {
            String title = input.getText().trim();
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            Task t = new Task(nextId++, title);
            tasks.addLast(t);          // O(1) on our list
            input.setText("");
            refreshList();
        });

        removeBtn.addActionListener((ActionEvent e) -> {
            int idx = list.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(this, "Select a task to remove.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            try {
                tasks.removeAt(idx);   // O(n)
                refreshList();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        doneBtn.addActionListener((ActionEvent e) -> {
            int idx = list.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(this, "Select a task to mark done.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            // Find by id via the ArrayList snapshot
            var snapshot = tasks.toArrayList();
            Task t = snapshot.get(idx);
            Task target = tasks.findFirst(x -> x.getId() == t.getId()); // O(n)
            if (target != null) {
                target.markDone();
                refreshList();
            }
        });

        reverseBtn.addActionListener((ActionEvent e) -> {
            if (tasks.isEmpty()) return;
            tasks.reverse();           // O(n)
            refreshList();
        });
    }

    private void refreshList() {
        listModel.clear();
        int i = 0;
        for (Task t : tasks.toArrayList()) {  // O(n)
            // Render like: 0) [ ] #1 Task title
            String line = String.format("%d) %s", i++, t.toString());
            listModel.addElement(line);
        }
    }

    public static void main(String[] args) {
        // Use the system look & feel (optional nicety)
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException ignored) {}
        SwingUtilities.invokeLater(() -> new TodoUI().setVisible(true));
    }
}
