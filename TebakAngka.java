import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import java.io.*;

public class TebakAngka extends JFrame {
    private int angkaRahasia;
    private int percobaan;
    private int skorTerbaik;
    private ArrayList<String> riwayatTebakan;
    
    // Components
    private JTextField inputTebakan;
    private JLabel labelPercobaan;
    private JLabel labelSkorTerbaik;
    private JLabel labelPesan;
    private JTextArea textAreaRiwayat;
    private JButton btnTebak;
    private JButton btnReset;
    
    private static final String SKOR_FILE = "skor_terbaik.txt";
    
    public TebakAngka() {
        setTitle("Game Tebak Angka");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 650);
        setLocationRelativeTo(null);
        setResizable(false);
        
        loadSkorTerbaik();
        initComponents();
        initGame();
        
        setVisible(true);
    }
    
    private void initComponents() {
        // Main panel dengan gradient
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(102, 126, 234);
                Color color2 = new Color(118, 75, 162);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Panel konten putih
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(30, 30, 30, 30)
        ));
        
        // Title
        JLabel titleLabel = new JLabel("TEBAK ANGKA");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(new Color(102, 126, 234));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Tebak angka antara 1 sampai 100");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        contentPanel.add(subtitleLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Info panel
        JPanel infoPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        infoPanel.setBackground(new Color(248, 249, 250));
        infoPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        infoPanel.setMaximumSize(new Dimension(400, 80));
        
        JLabel labelTextPercobaan = new JLabel("Percobaan:");
        labelTextPercobaan.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelTextPercobaan.setForeground(Color.GRAY);
        
        labelPercobaan = new JLabel("0");
        labelPercobaan.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelPercobaan.setForeground(new Color(102, 126, 234));
        
        JLabel labelTextSkor = new JLabel("Skor Terbaik:");
        labelTextSkor.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelTextSkor.setForeground(Color.GRAY);
        
        labelSkorTerbaik = new JLabel(skorTerbaik == 0 ? "-" : String.valueOf(skorTerbaik));
        labelSkorTerbaik.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelSkorTerbaik.setForeground(new Color(102, 126, 234));
        
        infoPanel.add(labelTextPercobaan);
        infoPanel.add(labelPercobaan);
        infoPanel.add(labelTextSkor);
        infoPanel.add(labelSkorTerbaik);
        
        contentPanel.add(infoPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Input field
        inputTebakan = new JTextField();
        inputTebakan.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        inputTebakan.setHorizontalAlignment(JTextField.CENTER);
        inputTebakan.setMaximumSize(new Dimension(400, 40));
        inputTebakan.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(221, 221, 221), 2, true),
            new EmptyBorder(5, 10, 5, 10)
        ));
        
        inputTebakan.addActionListener(e -> tebak());
        
        contentPanel.add(inputTebakan);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setMaximumSize(new Dimension(400, 45));
        
        btnTebak = createStyledButton("Tebak!", new Color(102, 126, 234));
        btnTebak.addActionListener(e -> tebak());
        
        btnReset = createStyledButton("Main Lagi", new Color(108, 117, 125));
        btnReset.addActionListener(e -> reset());
        
        buttonPanel.add(btnTebak);
        buttonPanel.add(btnReset);
        
        contentPanel.add(buttonPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Message label
        labelPesan = new JLabel(" ");
        labelPesan.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelPesan.setAlignmentX(Component.CENTER_ALIGNMENT);
        labelPesan.setOpaque(true);
        labelPesan.setBackground(Color.WHITE);
        labelPesan.setBorder(new EmptyBorder(10, 10, 10, 10));
        labelPesan.setMaximumSize(new Dimension(400, 50));
        
        contentPanel.add(labelPesan);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // History panel
        JLabel labelRiwayat = new JLabel("Riwayat Tebakan:");
        labelRiwayat.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelRiwayat.setForeground(new Color(102, 126, 234));
        labelRiwayat.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        textAreaRiwayat = new JTextArea("Belum ada tebakan");
        textAreaRiwayat.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textAreaRiwayat.setEditable(false);
        textAreaRiwayat.setBackground(new Color(248, 249, 250));
        textAreaRiwayat.setForeground(Color.GRAY);
        textAreaRiwayat.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(textAreaRiwayat);
        scrollPane.setPreferredSize(new Dimension(400, 120));
        scrollPane.setMaximumSize(new Dimension(400, 120));
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel historyPanel = new JPanel();
        historyPanel.setLayout(new BoxLayout(historyPanel, BoxLayout.Y_AXIS));
        historyPanel.setBackground(Color.WHITE);
        historyPanel.add(labelRiwayat);
        historyPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        historyPanel.add(scrollPane);
        historyPanel.setMaximumSize(new Dimension(400, 150));
        
        contentPanel.add(historyPanel);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        add(mainPanel);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void initGame() {
        Random random = new Random();
        angkaRahasia = random.nextInt(100) + 1;
        percobaan = 0;
        riwayatTebakan = new ArrayList<>();
        updateDisplay();
        labelPesan.setText(" ");
        labelPesan.setBackground(Color.WHITE);
        inputTebakan.setText("");
        inputTebakan.setEnabled(true);
        btnTebak.setEnabled(true);
        inputTebakan.requestFocus();
    }
    
    private void updateDisplay() {
        labelPercobaan.setText(String.valueOf(percobaan));
        labelSkorTerbaik.setText(skorTerbaik == 0 ? "-" : String.valueOf(skorTerbaik));
        
        if (riwayatTebakan.isEmpty()) {
            textAreaRiwayat.setText("Belum ada tebakan");
            textAreaRiwayat.setForeground(Color.GRAY);
            textAreaRiwayat.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        } else {
            StringBuilder sb = new StringBuilder();
            for (String riwayat : riwayatTebakan) {
                sb.append("- ").append(riwayat).append("\n");
            }
            textAreaRiwayat.setText(sb.toString());
            textAreaRiwayat.setForeground(new Color(102, 102, 102));
            textAreaRiwayat.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            textAreaRiwayat.setCaretPosition(0);
        }
    }
    
    private void tebak() {
        String input = inputTebakan.getText().trim();
        
        if (input.isEmpty()) {
            showMessage("Masukkan angka antara 1-100!", Color.WHITE);
            return;
        }
        
        try {
            int tebakan = Integer.parseInt(input);
            
            if (tebakan < 1 || tebakan > 100) {
                showMessage("Masukkan angka antara 1-100!", Color.WHITE);
                return;
            }
            
            percobaan++;
            riwayatTebakan.add(0, "Percobaan #" + percobaan + ": " + tebakan);
            
            if (tebakan == angkaRahasia) {
                showMessage("BENAR! Angkanya adalah " + angkaRahasia + "! (" + percobaan + " percobaan)", 
                           new Color(232, 245, 233));
                labelPesan.setForeground(new Color(56, 142, 60));
                inputTebakan.setEnabled(false);
                btnTebak.setEnabled(false);
                
                if (skorTerbaik == 0 || percobaan < skorTerbaik) {
                    skorTerbaik = percobaan;
                    saveSkorTerbaik();
                }
            } else if (tebakan > angkaRahasia) {
                showMessage("Terlalu tinggi! Coba angka yang lebih kecil.", 
                           new Color(255, 229, 229));
                labelPesan.setForeground(new Color(211, 47, 47));
            } else {
                showMessage("Terlalu rendah! Coba angka yang lebih besar.", 
                           new Color(227, 242, 253));
                labelPesan.setForeground(new Color(25, 118, 210));
            }
            
            updateDisplay();
            inputTebakan.setText("");
            inputTebakan.requestFocus();
            
        } catch (NumberFormatException e) {
            showMessage("Masukkan angka yang valid!", Color.WHITE);
        }
    }
    
    private void showMessage(String message, Color backgroundColor) {
        labelPesan.setText(message);
        labelPesan.setBackground(backgroundColor);
    }
    
    private void reset() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Mulai permainan baru?", 
            "Konfirmasi", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            initGame();
        }
    }
    
    private void loadSkorTerbaik() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SKOR_FILE))) {
            String line = reader.readLine();
            if (line != null) {
                skorTerbaik = Integer.parseInt(line);
            }
        } catch (IOException | NumberFormatException e) {
            skorTerbaik = 0;
        }
    }
    
    private void saveSkorTerbaik() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SKOR_FILE))) {
            writer.write(String.valueOf(skorTerbaik));
        } catch (IOException e) {
            System.err.println("Gagal menyimpan skor terbaik: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new TebakAngka());
    }
}
