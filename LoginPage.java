import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 * LoginPage.java
 * ---------------
 * The first screen of the Online Food Ordering System.
 * Provides OTP-based login with a colorful, maximized Swing UI.
 *
 * Flow:
 *  1. User enters Username + Phone Number → clicks "Send OTP"
 *  2. OTP is generated (shown in console + popup)
 *  3. User enters OTP → clicks "Verify OTP"
 *  4. On success → FoodPage opens; LoginPage disposes.
 */
public class LoginPage extends JFrame implements ActionListener {

    // ── UI Components ───────────────────────────────────────────────
    private JTextField txtUsername;
    private JTextField txtPhone;
    private JTextField txtOtp;
    private JButton btnSendOtp;
    private JButton btnVerifyOtp;
    private JLabel lblStatus;

    // ── Service ─────────────────────────────────────────────────────
    private final OtpService otpService = new OtpService();

    // ── Color Palette ────────────────────────────────────────────────
    static final Color PURPLE_HEADER  = new Color(0x6A1B9A);
    static final Color CREAM_BG       = new Color(0xFFF8E1);
    static final Color BEIGE_PANEL    = new Color(0xFFF3E0);
    static final Color BROWN_TEXT     = new Color(0x4E342E);
    static final Color TEAL           = new Color(0x009688);
    static final Color ORANGE         = new Color(0xFF6F00);
    static final Color RED_BTN        = new Color(0xD32F2F);
    static final Color GREEN_BTN      = new Color(0x2E7D32);

    // ─────────────────────────────────────────────────────────────────
    public LoginPage() {
        setTitle("🍔 Online Food Ordering System — Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ── Full-screen / Maximized ──────────────────────────────────
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(800, 600));

        buildUI();
        setVisible(true);
    }

    // ─────────────────────────────────────────────────────────────────
    //  UI Construction
    // ─────────────────────────────────────────────────────────────────
    private void buildUI() {
        // Root panel — cream background
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(CREAM_BG);
        setContentPane(root);

        // ── HEADER ──────────────────────────────────────────────────
        root.add(buildHeader(), BorderLayout.NORTH);

        // ── CENTER: card + decorative columns ───────────────────────
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(CREAM_BG);
        centerWrapper.add(buildCard());
        root.add(centerWrapper, BorderLayout.CENTER);

        // ── FOOTER ──────────────────────────────────────────────────
        root.add(buildFooter(), BorderLayout.SOUTH);
    }

    /** Purple banner at the top */
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PURPLE_HEADER);
        header.setBorder(new EmptyBorder(18, 30, 18, 30));

        JLabel title = new JLabel("🍽️  Online Food Ordering System", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Fast • Tasty • Delivered Hot", SwingConstants.CENTER);
        sub.setFont(new Font("Segoe UI", Font.ITALIC, 15));
        sub.setForeground(new Color(0xE1BEE7));

        JPanel texts = new JPanel(new GridLayout(2, 1, 0, 4));
        texts.setOpaque(false);
        texts.add(title);
        texts.add(sub);
        header.add(texts, BorderLayout.CENTER);
        return header;
    }

    /** Login card in the center */
    private JPanel buildCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(BEIGE_PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PURPLE_HEADER, 2, true),
            new EmptyBorder(35, 50, 35, 50)
        ));
        card.setPreferredSize(new Dimension(480, 480));

        // Card title
        JLabel cardTitle = new JLabel("🔐  Secure Login");
        cardTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        cardTitle.setForeground(PURPLE_HEADER);
        cardTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(cardTitle);
        card.add(Box.createVerticalStrut(8));

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(0xCE93D8));
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        card.add(sep);
        card.add(Box.createVerticalStrut(22));

        // ── Fields ──────────────────────────────────────────────────
        txtUsername = addField(card, "👤  Username");
        card.add(Box.createVerticalStrut(14));
        txtPhone    = addField(card, "📱  Phone Number");
        card.add(Box.createVerticalStrut(20));

        // Send OTP button
        btnSendOtp = styledButton("📨  Send OTP", TEAL);
        btnSendOtp.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSendOtp.addActionListener(this);
        card.add(btnSendOtp);
        card.add(Box.createVerticalStrut(20));

        // Separator
        JSeparator sep2 = new JSeparator();
        sep2.setForeground(new Color(0xCE93D8));
        sep2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        card.add(sep2);
        card.add(Box.createVerticalStrut(20));

        txtOtp = addField(card, "🔢  Enter OTP");
        card.add(Box.createVerticalStrut(18));

        // Verify OTP button
        btnVerifyOtp = styledButton("✅  Verify OTP", PURPLE_HEADER);
        btnVerifyOtp.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnVerifyOtp.addActionListener(this);
        card.add(btnVerifyOtp);
        card.add(Box.createVerticalStrut(16));

        // Status label
        lblStatus = new JLabel(" ", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblStatus.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblStatus.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        card.add(lblStatus);

        return card;
    }

    /** Reusable labeled text-field row */
    private JTextField addField(JPanel parent, String labelText) {
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(BROWN_TEXT);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        parent.add(lbl);
        parent.add(Box.createVerticalStrut(5));

        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setForeground(BROWN_TEXT);
        tf.setBackground(Color.WHITE);
        tf.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(0xCE93D8), 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        parent.add(tf);
        return tf;
    }

    /** Reusable styled button */
    private JButton styledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 30, 10, 30));
        btn.setMaximumSize(new Dimension(260, 42));
        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            Color orig = bg;
            public void mouseEntered(MouseEvent e) { btn.setBackground(bg.darker()); }
            public void mouseExited (MouseEvent e)  { btn.setBackground(orig); }
        });
        return btn;
    }

    /** Slim footer */
    private JPanel buildFooter() {
        JPanel footer = new JPanel();
        footer.setBackground(PURPLE_HEADER);
        footer.setBorder(new EmptyBorder(8, 0, 8, 0));
        JLabel lbl = new JLabel("© 2025 FoodExpress  |  OTP is simulated — check the console");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(new Color(0xE1BEE7));
        footer.add(lbl);
        return footer;
    }

    // ─────────────────────────────────────────────────────────────────
    //  Action Handling
    // ─────────────────────────────────────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSendOtp) {
            handleSendOtp();
        } else if (e.getSource() == btnVerifyOtp) {
            handleVerifyOtp();
        }
    }

    /** Validate inputs → generate OTP → show popup */
    private void handleSendOtp() {
        String username = txtUsername.getText().trim();
        String phone    = txtPhone.getText().trim();

        // Basic validation
        if (username.isEmpty()) {
            showStatus("⚠  Please enter a Username.", RED_BTN);
            return;
        }
        if (phone.isEmpty() || !phone.matches("\\d{10}")) {
            showStatus("⚠  Enter a valid 10-digit Phone Number.", RED_BTN);
            return;
        }

        // Generate OTP via service
        String otp = otpService.generateOtp();

        // Popup simulation
        JOptionPane.showMessageDialog(
            this,
            "📲  OTP Sent!\n\n"
            + "Your OTP is:  " + otp + "\n\n"
            + "(Simulation — real SMS not sent)",
            "OTP Simulation",
            JOptionPane.INFORMATION_MESSAGE
        );

        showStatus("✔  OTP sent! Enter it below and click Verify.", new Color(0x1B5E20));
    }

    /** Verify entered OTP → open FoodPage or show error */
    private void handleVerifyOtp() {
        String enteredOtp = txtOtp.getText().trim();

        if (enteredOtp.isEmpty()) {
            showStatus("⚠  Please enter the OTP.", RED_BTN);
            return;
        }

        if (otpService.verifyOtp(enteredOtp)) {
            String username = txtUsername.getText().trim();
            showStatus("✔  Login successful! Opening Food Menu...", GREEN_BTN);

            // Brief pause so user sees the success message
            Timer timer = new Timer(800, ev -> {
                new FoodPage(username);   // Open food page
                dispose();                 // Close login page
            });
            timer.setRepeats(false);
            timer.start();

        } else {
            showStatus("❌  Incorrect OTP. Please try again.", RED_BTN);
            txtOtp.setText("");
            txtOtp.requestFocus();
        }
    }

    /** Helper: update the status label */
    private void showStatus(String msg, Color color) {
        lblStatus.setText(msg);
        lblStatus.setForeground(color);
    }

    // ─────────────────────────────────────────────────────────────────
    //  Entry Point
    // ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        // Set system look-and-feel for consistent rendering
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        // Launch on Event Dispatch Thread
        SwingUtilities.invokeLater(LoginPage::new);
    }
}
