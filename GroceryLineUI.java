import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.Random;
import javax.swing.*;

public class GroceryLineUI extends JFrame {
    // Your custom list powers the line:
    private final SinglyLinkedList<Customer> line = new SinglyLinkedList<>();

    // UI models:
    private final DefaultListModel<String> logModel = new DefaultListModel<>();
    private final JLabel sizeLabel = new JLabel("Size: 0");
    private final JLabel headLabel = new JLabel("Head: (none)");
    private final JLabel tailLabel = new JLabel("Tail: (none)");
    private final JLabel etaLabel  = new JLabel("Est. wait: 0 min");

    private final LineCanvas canvas = new LineCanvas();
    private final JTextField nameField = new JTextField();
    private final JSpinner itemsSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 100, 1));
    private final JTextField removeNameField = new JTextField();

    private int nextId = 1;
    private final Random rnd = new Random();

    // For “real life” flavor:
    private static final String[] RANDOM_NAMES = {
        "Ava","Noah","Liam","Mia","Elena","Arjun","Zoe","Mateo","Isha","Leo",
        "Olivia","Ethan","Amara","Kai","Anaya","Lucas","Nora","Vihaan","Ivy","Aarav"
    };

    public GroceryLineUI() {
        super("Grocery Checkout Line — Singly Linked List (Visual)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 640);
        setLocationRelativeTo(null);

        // --- Left control panel (inputs + actions) ---
        JPanel left = new JPanel();
        left.setPreferredSize(new Dimension(320, 640));
        left.setLayout(new BorderLayout(10, 10));
        left.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        // Add panel
        JPanel addPanel = new JPanel(new GridBagLayout());
        addPanel.setBorder(BorderFactory.createTitledBorder("Add Customer"));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(4,4,4,4);
        gc.fill = GridBagConstraints.HORIZONTAL;

        JButton rndNameBtn = new JButton("Random");
        rndNameBtn.addActionListener(e -> nameField.setText(RANDOM_NAMES[rnd.nextInt(RANDOM_NAMES.length)]));

        gc.gridx=0; gc.gridy=0; addPanel.add(new JLabel("Name:"), gc);
        gc.gridx=1; gc.gridy=0; addPanel.add(nameField, gc);
        gc.gridx=2; gc.gridy=0; addPanel.add(rndNameBtn, gc);

        gc.gridx=0; gc.gridy=1; addPanel.add(new JLabel("Items:"), gc);
        gc.gridx=1; gc.gridy=1; addPanel.add(itemsSpinner, gc);

        JButton addTailBtn = new JButton("Add to End (enqueue) — O(1)");
        addTailBtn.addActionListener(this::handleAddTail);

        JButton addHeadBtn = new JButton("Add VIP to Front — O(1)");
        addHeadBtn.addActionListener(this::handleAddHead);

        gc.gridwidth = 3;
        gc.gridx=0; gc.gridy=2; addPanel.add(addTailBtn, gc);
        gc.gridx=0; gc.gridy=3; addPanel.add(addHeadBtn, gc);

        // Serve panel
        JPanel servePanel = new JPanel(new GridLayout(0,1,6,6));
        servePanel.setBorder(BorderFactory.createTitledBorder("Serve / Modify"));
        JButton serveBtn = new JButton("Serve Next (dequeue) — O(1)");
        serveBtn.addActionListener(this::handleServeNext);

        JPanel removeRow = new JPanel(new BorderLayout(6,6));
        removeRow.add(new JLabel("Remove by Name (first match) — O(n):"), BorderLayout.NORTH);
        removeRow.add(removeNameField, BorderLayout.CENTER);
        JButton removeBtn = new JButton("Remove");
        removeBtn.addActionListener(this::handleRemoveByName);
        removeRow.add(removeBtn, BorderLayout.EAST);

        JButton reverseBtn = new JButton("Reverse Line — O(n)");
        reverseBtn.addActionListener(e -> {
            if (line.isEmpty()) { toast("Line is empty."); return; }
            line.reverse();
            log("Reverse line (O(n))");
            refresh();
        });

        servePanel.add(serveBtn);
        servePanel.add(removeRow);
        servePanel.add(reverseBtn);

        // Stats panel
        JPanel stats = new JPanel(new GridLayout(0,1,2,2));
        stats.setBorder(BorderFactory.createTitledBorder("Live Stats"));
        stats.add(sizeLabel);
        stats.add(headLabel);
        stats.add(tailLabel);
        stats.add(etaLabel);

        // Legend panel
        JTextArea legend = new JTextArea(
            """
            Complexity Legend:
            • Add to End (enqueue): O(1) — uses tail pointer
            • Add VIP to Front:     O(1) — update head
            • Serve Next:           O(1) — remove head
            • Remove by Name:       O(n) — scan until match
            • Reverse:              O(n) — in-place pointer flip
            """);
        legend.setEditable(false);
        legend.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        legend.setBorder(BorderFactory.createTitledBorder("Learning Notes"));

        // Log
        JList<String> logList = new JList<>(logModel);
        JScrollPane logScroll = new JScrollPane(logList);
        logScroll.setBorder(BorderFactory.createTitledBorder("Event Log"));

        JPanel leftTop = new JPanel(new GridLayout(0,1,10,10));
        leftTop.add(addPanel);
        leftTop.add(servePanel);
        leftTop.add(stats);

        left.add(leftTop, BorderLayout.NORTH);
        left.add(legend, BorderLayout.CENTER);
        left.add(logScroll, BorderLayout.SOUTH);

        // --- Center: canvas shows nodes with arrows ---
        canvas.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // Layout
        setLayout(new BorderLayout(10,10));
        add(left, BorderLayout.WEST);
        add(new JScrollPane(canvas), BorderLayout.CENTER);

        // Seed a couple of customers to make it fun
        seedDemo();
        refresh();
    }

    private void seedDemo() {
        addCustomerTail(randomName(), 6, false);
        addCustomerTail(randomName(), 3, false);
        addCustomerTail(randomName(), 9, false);
    }

    private String randomName() {
        return RANDOM_NAMES[rnd.nextInt(RANDOM_NAMES.length)];
    }

    /** Actions */
    private void handleAddTail(ActionEvent e) {
        String name = nameField.getText().trim();
        if (name.isEmpty()) name = randomName();
        int items = (Integer) itemsSpinner.getValue();
        addCustomerTail(name, items, true);
    }

    private void addCustomerTail(String name, int items, boolean verbose) {
        Customer c = new Customer(nextId++, name, items);
        line.addLast(c); // O(1)
        if (verbose) log("Add to end: " + c + " (O(1))");
        refresh();
        nameField.setText("");
    }

    private void handleAddHead(ActionEvent e) {
        String name = nameField.getText().trim();
        if (name.isEmpty()) name = "VIP-" + randomName();
        int items = (Integer) itemsSpinner.getValue();
        Customer c = new Customer(nextId++, name, items);
        line.addFirst(c); // O(1)
        log("Add VIP to front: " + c + " (O(1))");
        refresh();
        nameField.setText("");
    }

    private void handleServeNext(ActionEvent e) {
        if (line.isEmpty()) { toast("Line is empty."); return; }
        Customer served = line.removeFirst(); // O(1)
        log("Served: " + served + " (O(1))");
        refresh();
    }

    private void handleRemoveByName(ActionEvent e) {
        String name = removeNameField.getText().trim();
        if (name.isEmpty()) { toast("Enter a name to remove."); return; }
        boolean ok = line.removeFirstMatch(c -> c.getName().equalsIgnoreCase(name)); // O(n)
        log(ok ? ("Removed first match with name: " + name + " (O(n))")
               : ("No customer named '" + name + "'"));
        refresh();
        removeNameField.setText("");
    }

    /** UI Helpers */
    private void refresh() {
        sizeLabel.setText("Size: " + line.size());
        var arr = line.toArrayList();
        if (arr.isEmpty()) {
            headLabel.setText("Head: (none)");
            tailLabel.setText("Tail: (none)");
            etaLabel.setText("Est. wait: 0 min");
        } else {
            headLabel.setText("Head: " + arr.get(0));
            tailLabel.setText("Tail: " + arr.get(arr.size()-1));
            etaLabel.setText("Est. wait: ~" + estimateMinutes(arr) + " min");
        }
        canvas.repaint();
    }

    private int estimateMinutes(java.util.ArrayList<Customer> customers) {
        // assume ~15 sec per item -> items/4 minutes (rough, rounded)
        int items = customers.stream().mapToInt(Customer::getItems).sum();
        double minutes = items / 4.0;
        return (int)Math.ceil(minutes);
    }

    private void log(String s) {
        logModel.addElement(s);
        // keep list short
        if (logModel.size() > 200) logModel.remove(0);
    }

    private void toast(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Canvas that draws the linked list as boxes with arrows */
    private class LineCanvas extends JPanel {
        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            var customers = line.toArrayList();
            int x = 30, y = 80;
            int cardW = 210, cardH = 70;
            int gap = 40;

            g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));

            // Title
            g.setFont(getFont().deriveFont(Font.BOLD, 18f));
            g.drawString("Checkout Lane (Head ➜ Tail)", 30, 30);
            g.setFont(getFont().deriveFont(13f));

            // Draw empty state
            if (customers.isEmpty()) {
                g.drawString("The line is empty. Add customers on the left.", 30, 60);
                setPreferredSize(new Dimension(900, 300));
                revalidate();
                return;
            }

            // Draw nodes
            for (int i = 0; i < customers.size(); i++) {
                Customer c = customers.get(i);

                // Card
                Shape card = new RoundRectangle2D.Float(x, y, cardW, cardH, 16, 16);
                g.setColor(new Color(245, 248, 255));
                g.fill(card);
                g.setColor(new Color(70, 110, 190));
                g.setStroke(new BasicStroke(2f));
                g.draw(card);

                // Content
                int textX = x + 12;
                int textY = y + 22;
                g.setColor(Color.DARK_GRAY);
                g.drawString(c.toString(), textX, textY);
                g.setColor(new Color(120,120,120));
                g.drawString("Node " + i + (i==0 ? " (HEAD)" : (i==customers.size()-1 ? " (TAIL)" : "")), textX, textY + 18);
                g.drawString("→ next", textX, textY + 36);

                // Arrow to next
                if (i < customers.size() - 1) {
                    int ax1 = x + cardW;
                    int ay1 = y + cardH/2;
                    int ax2 = x + cardW + gap - 10;
                    int ay2 = ay1;
                    g.setColor(new Color(60,60,60));
                    g.setStroke(new BasicStroke(2f));
                    g.drawLine(ax1, ay1, ax2, ay2);
                    // arrow head
                    int ah = 6;
                    g.fillPolygon(new int[]{ax2, ax2 - ah, ax2 - ah},
                                  new int[]{ay2, ay2 - ah, ay2 + ah}, 3);
                }

                x += cardW + gap;

                // Wrap to next line if needed
                if (x + cardW + gap > Math.max(getWidth(), 900)) {
                    x = 30;
                    y += cardH + 50;
                }
            }

            // ensure scroll area big enough
            setPreferredSize(new Dimension(Math.max(900, x + 50), y + cardH + 80));
            revalidate();
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new GroceryLineUI().setVisible(true));
    }
}
