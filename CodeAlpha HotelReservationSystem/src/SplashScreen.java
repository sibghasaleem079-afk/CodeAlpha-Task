package src;
import javax.swing.*;
import java.awt.*;
public class SplashScreen extends JFrame {
    private JProgressBar progressBar;
    private JLabel percentageLabel;
    public SplashScreen() {
        setTitle("Hotel Reservation System");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setBackground(new Color(240,248,255));
        setLayout(null);
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(25,118,210));
        topPanel.setBounds(0, 0, 700, 100);
        topPanel.setLayout(null);
        add(topPanel);
        JLabel title = new JLabel("HOTEL RESERVATION SYSTEM");
        title.setBounds(100, 25, 520, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        topPanel.add(title);
        JLabel welcome = new JLabel("Welcome");
        welcome.setBounds(290, 130, 200, 30);
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        add(welcome);
        JLabel loading = new JLabel("Loading Application...");
        loading.setBounds(250, 180, 220, 25);
        loading.setFont(new Font("Arial", Font.PLAIN, 18));
        add(loading);
        progressBar = new JProgressBar();
        progressBar.setBounds(120, 240, 460, 25);
        progressBar.setForeground(new Color(25,118,210));
        progressBar.setStringPainted(false);
        add(progressBar);
        percentageLabel = new JLabel("0%");
        percentageLabel.setBounds(330, 275, 80, 30);
        percentageLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(percentageLabel);
        setVisible(true);
        loading();
    }
    private void loading() {
        new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                try {
                    Thread.sleep(40);
                }
                catch (Exception e) {
                }
                progressBar.setValue(i);
                percentageLabel.setText(i + "%");
            }
            dispose();
            new LoginPage();
        }).start();
    }
}