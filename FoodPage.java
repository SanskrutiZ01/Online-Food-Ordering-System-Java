import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * FoodPage.java
 * --------------
 * The main food-ordering screen.
 *
 * Features:
 *  - JComboBox for 12 food items with prices
 *  - Quantity field
 *  - Add Item, Generate Bill, Save Order, Clear, Place Order buttons
 *  - JTextArea bill display + large TOTAL label
 *  - Saves bill to "order.txt"
 */
public class FoodPage extends JFrame implements ActionListener {

    // ── Food Data ────────────────────────────────────────────────────
    private static final String[] FOOD_ITEMS = {
        "Pizza       - ₹120",
        "Burger      - ₹80",
        "Sandwich    - ₹60",
        "Diet Coke   - ₹40",
        "Fries       - ₹50",
        "Pasta       - ₹90",
        "Noodles     - ₹70",
        "Momos       - ₹60",
        "Cold Coffee - ₹80",
        "Tea         - ₹20",
        "Ice Cream   - ₹50",
        "Samosa      - ₹15"
    };

    private static final int[] FOOD_PRICES = {
        120, 80, 60, 40, 50, 90, 70, 60, 80, 20, 50, 15
    };

    // ── State ────────────────────────────────────────────────────────
    private final String customerName;
    private final ArrayList<String> orderItems = new ArrayList<>();
    private int totalAmount = 0;

    // ── Components ───────────────────────────────────────────────────
    private JComboBox<String> cmbFood;
    private JTextField        txtQty;
    private JTextArea         txtBill;
    private JLabel            lblTotal;
    private JLabel            lblWelcome;

    // ── Buttons ──────────────────────────────────────────────────────
    private JButton btnAdd;
    private JButton btnGenerate;
    private JButton btnSave;
    private JButton btnClear;
    private JButton btnPlace;

    // ── Colors (reused from LoginPage palette) ───────────────────────
    private static final Color PURPLE_HEADER = LoginPage.PURPLE_HEADER;
    private static final Color CREAM_BG      = LoginPage.CREAM_BG;
    private static final Color BEIGE_PANEL   = LoginPage.BEIGE_PANEL;
    private static final Color BROWN_TEXT    = LoginPage.BROWN_TEXT;
    private static final Color TEAL          = LoginPage.TEAL;
    private static final Color ORANGE        = new Color(0xFF6F00);
    private static final Color RED_BTN       = new Color(0xD32F2F);
    private static final Color GREEN_BTN     = new Color(0x2E7D32);

    // ─────────────────────────────────────────────────────────────────
    public FoodPage(String customerName) {
        this.customerName = customerName;

        setTitle("🍽️  Online Food Ordering — " + customerName);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(900, 650));

        buildUI();
        setVisible(true);
    }

    // ─────────────────────────────────────────────────────────────────
    //  UI Construction
    // ─────────────────────────────────────────────────────────────────
    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(CREAM_BG);
        setContentPane(root);

        root.add(buildHeader(),      BorderLayout.NORTH);
        root.add(buildMainArea(),    BorderLayout.CENTER);
        root.add(buildFooter(),      BorderLayout.SOUTH);
    }

    /** Purple header with welcome message */
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PURPLE_HEADER);
        header.setBorder(new EmptyBorder(14, 24, 14, 24));

        JLabel title = new JLabel("🍔  Online Food Ordering System", SwingConstants.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        lblWelcome = new JLabel("Welcome, " + customerName + "! 😊", SwingConstants.RIGHT);
        lblWelcome.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        lblWelcome.setForeground(new Color(0xE1BEE7));

        header.add(title,     BorderLayout.WEST);
        header.add(lblWelcome, BorderLayout.EAST);
        return header;
    }

    /**
     * Main area split into:
     *   LEFT  — ordering controls
     *   RIGHT — bill display + total
     */
    private JSplitPane buildMainArea() {
        JSplitPane split = new JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT,
            buildOrderPanel(),
            buildBillPanel()
        );
        split.setDividerLocation(420);
        split.setDividerSize(6);
        split.setBorder(null);
        split.setResizeWeight(0.4);
        split.setBackground(CREAM_BG);
        return split;
    }

    // ── LEFT PANEL ────────────────────────────────────────────────────
    private JPanel buildOrderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BEIGE_PANEL);
        panel.setBorder(new EmptyBorder(24, 28, 24, 20));

        // Section title
        addSectionTitle(panel, "🛒  Place Your Order");
        panel.add(Box.createVerticalStrut(18));

        // Food item label + combo
        addLabel(panel, "Select Food Item:");
        cmbFood = new JComboBox<>(FOOD_ITEMS);
        cmbFood.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cmbFood.setBackground(Color.WHITE);
        cmbFood.setForeground(BROWN_TEXT);
        cmbFood.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cmbFood.setBorder(new LineBorder(new Color(0xCE93D8), 1, true));
        panel.add(cmbFood);
        panel.add(Box.createVerticalStrut(16));

        // Quantity label + field
        addLabel(panel, "Quantity:");
        txtQty = new JTextField();
        txtQty.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtQty.setForeground(BROWN_TEXT);
        txtQty.setBackground(Color.WHITE);
        txtQty.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(0xCE93D8), 1, true),
            new EmptyBorder(5, 10, 5, 10)
        ));
        txtQty.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        panel.add(txtQty);
        panel.add(Box.createVerticalStrut(24));

        // ── Buttons ──────────────────────────────────────────────────
        btnAdd      = makeBtn("➕  Add Item",      TEAL);
        btnGenerate = makeBtn("📋  Generate Bill",  PURPLE_HEADER);
        btnSave     = makeBtn("💾  Save Order",     ORANGE);
        btnClear    = makeBtn("🗑️  Clear",          RED_BTN);
        btnPlace    = makeBtn("🚀  Place Order",    GREEN_BTN);

        for (JButton btn : new JButton[]{btnAdd, btnGenerate, btnSave, btnClear, btnPlace}) {
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            btn.addActionListener(this);
            panel.add(btn);
            panel.add(Box.createVerticalStrut(10));
        }

        panel.add(Box.createVerticalGlue());

        // ── Live item list ────────────────────────────────────────────
        addSectionTitle(panel, "📌  Items Added:");
        panel.add(Box.createVerticalStrut(6));
        // (shown in bill area; this is a reminder label)
        JLabel hint = new JLabel("  Use 'Generate Bill' to see full details.");
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        hint.setForeground(new Color(0x8D6E63));
        panel.add(hint);

        return panel;
    }

    // ── RIGHT PANEL ───────────────────────────────────────────────────
    private JPanel buildBillPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(CREAM_BG);
        panel.setBorder(new EmptyBorder(24, 16, 24, 28));

        // Section title
        JLabel billTitle = new JLabel("🧾  Bill Summary");
        billTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        billTitle.setForeground(PURPLE_HEADER);
        panel.add(billTitle, BorderLayout.NORTH);

        // Bill textarea
        txtBill = new JTextArea();
        txtBill.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtBill.setForeground(BROWN_TEXT);
        txtBill.setBackground(new Color(0xFFFDE7));   // light yellow
        txtBill.setBorder(new EmptyBorder(12, 14, 12, 14));
        txtBill.setEditable(false);
        txtBill.setLineWrap(false);
        txtBill.setText(getPlaceholderBill());

        JScrollPane scroll = new JScrollPane(txtBill);
        scroll.setBorder(new LineBorder(new Color(0xCE93D8), 1, true));
        panel.add(scroll, BorderLayout.CENTER);

        // ── TOTAL label (large, prominent) ───────────────────────────
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        totalPanel.setBackground(CREAM_BG);

        lblTotal = new JLabel("TOTAL:  ₹0");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTotal.setForeground(PURPLE_HEADER);
        lblTotal.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PURPLE_HEADER, 2, true),
            new EmptyBorder(8, 20, 8, 20)
        ));
        lblTotal.setOpaque(true);
        lblTotal.setBackground(new Color(0xF3E5F5));

        totalPanel.add(lblTotal);
        panel.add(totalPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ─────────────────────────────────────────────────────────────────
    //  Helper UI builders
    // ─────────────────────────────────────────────────────────────────
    private void addSectionTitle(JPanel p, String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setForeground(PURPLE_HEADER);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lbl);
    }

    private void addLabel(JPanel p, String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(BROWN_TEXT);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lbl);
        p.add(Box.createVerticalStrut(5));
    }

    private JButton makeBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 18, 10, 18));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(bg.darker()); }
            public void mouseExited (MouseEvent e) { btn.setBackground(bg); }
        });
        return btn;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel();
        footer.setBackground(PURPLE_HEADER);
        footer.setBorder(new EmptyBorder(7, 0, 7, 0));
        JLabel lbl = new JLabel("© 2025 FoodExpress  |  Enjoy your meal! 🍽️");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(new Color(0xE1BEE7));
        footer.add(lbl);
        return footer;
    }

    private String getPlaceholderBill() {
        return "  Add items and click 'Generate Bill'\n"
             + "  to see your order summary here.\n\n"
             + "  ────────────────────────────────\n"
             + "  Tip: You can add multiple items!\n"
             + "  ────────────────────────────────";
    }

    // ─────────────────────────────────────────────────────────────────
    //  Action Handling
    // ─────────────────────────────────────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if      (src == btnAdd)      handleAddItem();
        else if (src == btnGenerate) handleGenerateBill();
        else if (src == btnSave)     handleSaveOrder();
        else if (src == btnClear)    handleClear();
        else if (src == btnPlace)    handlePlaceOrder();
    }

    /** Validate qty → compute cost → add to list */
    private void handleAddItem() {
        String qtyStr = txtQty.getText().trim();

        // Validate quantity
        if (qtyStr.isEmpty()) {
            showError("Please enter a quantity.");
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(qtyStr);
            if (qty <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            showError("Quantity must be a positive whole number.");
            return;
        }

        int idx   = cmbFood.getSelectedIndex();
        String itemName = FOOD_ITEMS[idx].split("-")[0].trim();
        int    price    = FOOD_PRICES[idx];
        int    cost     = price * qty;

        // Build line: e.g.  "Pizza         x2   = ₹240"
        String line = String.format("%-16s x%-3d  = ₹%d", itemName, qty, cost);
        orderItems.add(line);
        totalAmount += cost;

        lblTotal.setText("TOTAL:  ₹" + totalAmount);
        txtQty.setText("");

        // Refresh bill area with live list
        refreshLiveBill();

        JOptionPane.showMessageDialog(this,
            "✅  Added: " + itemName + " x" + qty + " = ₹" + cost,
            "Item Added", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Show running list in bill area (without full header) */
    private void refreshLiveBill() {
        if (orderItems.isEmpty()) {
            txtBill.setText(getPlaceholderBill());
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("  Items in cart:\n");
        sb.append("  ─────────────────────────────────────\n");
        for (String item : orderItems) {
            sb.append("  ").append(item).append("\n");
        }
        sb.append("  ─────────────────────────────────────\n");
        sb.append("  Items: ").append(orderItems.size()).append("\n");
        txtBill.setText(sb.toString());
    }

    /** Generate full formatted bill with customer, date, items, total */
    private void handleGenerateBill() {
        if (orderItems.isEmpty()) {
            showError("No items added yet. Please add items first.");
            return;
        }

        String dateTime = new SimpleDateFormat("dd-MM-yyyy  HH:mm:ss").format(new Date());

        StringBuilder bill = new StringBuilder();
        bill.append("  ╔══════════════════════════════════════╗\n");
        bill.append("  ║       🍽️  FOOD EXPRESS RECEIPT        ║\n");
        bill.append("  ╚══════════════════════════════════════╝\n");
        bill.append("  Customer : ").append(customerName).append("\n");
        bill.append("  Date     : ").append(dateTime).append("\n");
        bill.append("  ──────────────────────────────────────\n");
        bill.append("  ITEM               QTY    AMOUNT\n");
        bill.append("  ──────────────────────────────────────\n");
        for (String item : orderItems) {
            bill.append("  ").append(item).append("\n");
        }
        bill.append("  ──────────────────────────────────────\n");
        bill.append(String.format("  %-28s ₹%d%n", "TOTAL AMOUNT:", totalAmount));
        bill.append("  ══════════════════════════════════════\n");
        bill.append("  Thank you for ordering! Enjoy your meal 😊\n");

        txtBill.setText(bill.toString());
        lblTotal.setText("TOTAL:  ₹" + totalAmount);
    }

    /** Save the current bill text to order.txt */
    private void handleSaveOrder() {
        if (orderItems.isEmpty()) {
            showError("Nothing to save. Add items first.");
            return;
        }
        // Force generate bill before saving
        handleGenerateBill();

        String content = txtBill.getText();
        try (FileWriter fw = new FileWriter("order.txt", false)) {
            fw.write(content);
            JOptionPane.showMessageDialog(this,
                "💾  Order saved to  'order.txt'  successfully!\n"
                + "You can find it in the same folder as the program.",
                "Order Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            showError("Could not save file: " + ex.getMessage());
        }
    }

    /** Reset all data */
    private void handleClear() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Clear all items and reset the order?",
            "Confirm Clear", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            orderItems.clear();
            totalAmount = 0;
            txtQty.setText("");
            lblTotal.setText("TOTAL:  ₹0");
            txtBill.setText(getPlaceholderBill());
        }
    }

    /** Place order — show success popup, reset state */
    private void handlePlaceOrder() {
        if (orderItems.isEmpty()) {
            showError("Your cart is empty. Please add items before placing an order.");
            return;
        }

        // Show success message
        JOptionPane.showMessageDialog(this,
            "🎉  Your order has been placed successfully!\n\n"
            + "  Customer : " + customerName + "\n"
            + "  Items    : " + orderItems.size() + "\n"
            + "  Amount   : ₹" + totalAmount + "\n\n"
            + "  Estimated delivery: 25–35 minutes 🚴",
            "Order Placed! 🚀",
            JOptionPane.INFORMATION_MESSAGE);

        // Reset for new order
        orderItems.clear();
        totalAmount = 0;
        txtQty.setText("");
        lblTotal.setText("TOTAL:  ₹0");
        txtBill.setText("  ✅ Order placed! Start a new order below.\n\n"
                      + "  ─────────────────────────────────────────\n"
                      + "  Select items and click Add to begin. 😊\n"
                      + "  ─────────────────────────────────────────");
    }

    /** Reusable error popup */
    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
