import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class BrowserGUI {
    private BrowserLogic logic = new BrowserLogic();
    private JFrame frame;
    private JTextField urlInput, categoryInput;
    private JTextArea mainMonitor, bookmarkVault;
    private String currentUrl = "";

    // --- COLOR PALETTE ---
    Color colDeepBlue = new Color(169, 192, 245); 
    Color colMidBlue  = new Color(181, 218, 247); 
    Color colSoftCyan = new Color(192, 237, 248); 
    Color colNavy     = new Color(40, 60, 80);    

    public BrowserGUI() {
        frame = new JFrame("Pro Browser Control Center");
        frame.setSize(1000, 750); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // --- 1. TOP NAVIGATION ---
        JPanel headerContainer = new JPanel(new BorderLayout(0, 15)); 
        headerContainer.setBackground(colDeepBlue);
        headerContainer.setBorder(new EmptyBorder(20, 20, 15, 20));

        JLabel logo = new JLabel("WELCOME TO BROWSER MANAGER", SwingConstants.CENTER);
        logo.setFont(new Font("Verdana", Font.BOLD, 22)); 
        logo.setForeground(colNavy);
        headerContainer.add(logo, BorderLayout.NORTH);
        startTitleGlow(logo); 

        JPanel actionRow = new JPanel(new BorderLayout(15, 0));
        actionRow.setOpaque(false);

        JPanel inputGroup = new JPanel(new GridLayout(1, 2, 12, 0));
        inputGroup.setOpaque(false);
        urlInput = createField("  🌐  URL...");
        categoryInput = createField("  ⭐  Bookmark..."); 
        inputGroup.add(urlInput);
        inputGroup.add(categoryInput);
        actionRow.add(inputGroup, BorderLayout.CENTER);

        // --- BUTTON GROUP (Updated for Forward Button) ---
        JPanel btnGroup = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnGroup.setOpaque(false);
        
        JButton backBtn = createBtn("←", 50);
        JButton forwardBtn = createBtn("→", 50); // Added Forward Button
        JButton goBtn = createBtn("GO", 70);
        JButton saveBtn = createBtn("SAVE", 80);
        
        btnGroup.add(backBtn); 
        btnGroup.add(forwardBtn); // Added to UI
        btnGroup.add(goBtn); 
        btnGroup.add(saveBtn);
        
        actionRow.add(btnGroup, BorderLayout.EAST);
        headerContainer.add(actionRow, BorderLayout.CENTER);

        // --- 2. MAIN 2-COLUMN BODY ---
        JPanel body = new JPanel(new GridLayout(1, 2, 20, 0));
        body.setBackground(colSoftCyan);
        body.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel monitorPanel = createColPanel("LIVE MONITOR", colMidBlue);
        mainMonitor = createColTextArea();
        mainMonitor.setFont(new Font("Consolas", Font.BOLD, 16));
        monitorPanel.add(new JScrollPane(mainMonitor), BorderLayout.CENTER);
        
        JPanel vaultPanel = createColPanel("BOOKMARK VAULT", Color.WHITE);
        bookmarkVault = createColTextArea();
        vaultPanel.add(new JScrollPane(bookmarkVault), BorderLayout.CENTER);

        body.add(monitorPanel); 
        body.add(vaultPanel);

        // --- 3. FOOTER ---
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(colDeepBlue);
        footer.setBorder(new EmptyBorder(10, 25, 10, 25));
        
        JLabel status = new JLabel("SYSTEM STATUS: ONLINE");
        status.setFont(new Font("Verdana", Font.BOLD, 11));
        status.setForeground(colNavy);
        footer.add(status, BorderLayout.WEST);

        JButton popularBtn = createBtn("VIEW POPULAR SITES", 200);
        footer.add(popularBtn, BorderLayout.EAST);

        // --- LOGIC ATTACHMENT ---
        goBtn.addActionListener(e -> {
            String rawUrl = urlInput.getText();
            String cleanUrl = rawUrl.replace("  🌐  ", "").trim();

            if(!cleanUrl.isEmpty() && !cleanUrl.equals("URL...")){
                logic.visit(cleanUrl);
                currentUrl = cleanUrl;
                animateText(mainMonitor, "SYSTEM: Accessing " + cleanUrl + "\n\nWaiting for activity...");
                refreshVault();
            } else {
                animateText(mainMonitor, "SYSTEM ERROR: Please enter a valid URL.");
            }
        });

        backBtn.addActionListener(e -> {
            String prev = logic.back();
            currentUrl = prev; // Update currentUrl so "SAVE" works on the navigated page
            animateText(mainMonitor, "SYSTEM: Navigating Back to " + prev);
            refreshVault();
        });

        // --- FORWARD BUTTON LOGIC ---
        forwardBtn.addActionListener(e -> {
            String next = logic.forward();
            currentUrl = next; // Update currentUrl
            animateText(mainMonitor, "SYSTEM: Navigating Forward to " + next);
            refreshVault();
        });

        saveBtn.addActionListener(e -> {
            String rawCat = categoryInput.getText();
            String cleanCat = rawCat.replace("  ⭐  ", "").trim();
            
            if(!cleanCat.isEmpty() && !cleanCat.equals("Bookmark...") && !currentUrl.isEmpty()){
                logic.addBookmark(cleanCat, currentUrl);
                animateText(mainMonitor, "SUCCESS: Site encrypted and saved in [" + cleanCat.toUpperCase() + "]");
                refreshVault();
            } else {
                animateText(mainMonitor, "SYSTEM ERROR: Cannot save. Visit a site first.");
            }
        });

        popularBtn.addActionListener(e -> {
            List<String> top = logic.getTop5();
            animateText(mainMonitor, "TRAFFIC ANALYSIS:\n\n" + (top.isEmpty() ? "No history recorded." : String.join("\n", top)));
        });

        frame.add(headerContainer, BorderLayout.NORTH);
        frame.add(body, BorderLayout.CENTER);
        frame.add(footer, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        refreshVault(); 
    }

    private void refreshVault() {
        String bookmarks = logic.getBookmarks();
        String cleanDisplay = bookmarks.replace(" (TreeMap)", "");
        bookmarkVault.setText(cleanDisplay.isEmpty() ? "No bookmarks saved." : cleanDisplay);
    }

    // --- ANIMATIONS & HELPERS (Unchanged) ---
    private void startTitleGlow(JLabel label) {
        Timer timer = new Timer(100, null);
        final float[] h = {0.6f}; 
        timer.addActionListener(e -> {
            h[0] += 0.01f;
            if(h[0] > 0.7f) h[0] = 0.55f;
            label.setForeground(Color.getHSBColor(h[0], 0.7f, 0.45f));
        });
        timer.start();
    }

    private void animateText(JTextArea area, String msg) {
        area.setText("");
        Timer t = new Timer(15, null);
        final int[] i = {0};
        t.addActionListener(e -> {
            if(i[0] < msg.length()){
                area.append(String.valueOf(msg.charAt(i[0])));
                i[0]++;
            } else { t.stop(); }
        });
        t.start();
    }

    private JPanel createColPanel(String title, Color bg) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(bg);
        p.setBorder(BorderFactory.createLineBorder(colDeepBlue, 2));
        JLabel l = new JLabel(title, SwingConstants.CENTER);
        l.setFont(new Font("Verdana", Font.BOLD, 14));
        l.setBorder(new EmptyBorder(12, 0, 12, 0));
        l.setForeground(colNavy);
        p.add(l, BorderLayout.NORTH);
        return p;
    }

    private JTextArea createColTextArea() {
        JTextArea a = new JTextArea();
        a.setEditable(false);
        a.setOpaque(false);
        a.setForeground(colNavy);
        a.setFont(new Font("Segoe UI", Font.BOLD, 15));
        a.setBorder(new EmptyBorder(20, 20, 20, 20));
        a.setLineWrap(true);
        a.setWrapStyleWord(true);
        return a;
    }

    private JTextField createField(String hint) {
        JTextField tf = new JTextField(hint);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colMidBlue, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        tf.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (tf.getText().equals(hint)) tf.setText("");
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (tf.getText().isEmpty()) tf.setText(hint);
            }
        });
        return tf;
    }

    private JButton createBtn(String t, int w) {
        JButton b = new JButton(t);
        b.setPreferredSize(new Dimension(w, 40));
        b.setBackground(colMidBlue);
        b.setFont(new Font("Verdana", Font.BOLD, 12));
        b.setForeground(colNavy);
        b.setFocusPainted(false);
        
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { 
                b.setBackground(Color.WHITE); 
                b.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
            }
            public void mouseExited(MouseEvent e) { 
                b.setBackground(colMidBlue); 
            }
        });
        return b;
    }

    public static void main(String[] args) { 
        SwingUtilities.invokeLater(() -> new BrowserGUI()); 
    }
}