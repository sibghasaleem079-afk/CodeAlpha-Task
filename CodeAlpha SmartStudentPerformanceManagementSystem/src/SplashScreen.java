import javax.swing.*;
import java.awt.*;
public class SplashScreen extends JFrame {
    SplashScreen() {
        setTitle("Smart Student Performance Management System");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        // Main Background Panel
        JPanel panel = new JPanel();
        panel.setBounds(0,0,700,500);
        panel.setBackground(new Color(240,255,240));
        panel.setLayout(null);
        // Logo Circle
        JLabel logo = new JLabel("SSP", SwingConstants.CENTER);
        logo.setBounds(270,50,160,160);
        logo.setFont(new Font("Arial",Font.BOLD,45));
        logo.setForeground(Color.WHITE);
        logo.setBackground(new Color(0,120,60));
        logo.setOpaque(true);
        logo.setBorder(BorderFactory.createLineBorder(
                new Color(0,90,45),5));
        panel.add(logo);
        // App Name
        JLabel title = new JLabel(
                "Smart Student Performance",
                SwingConstants.CENTER);
        title.setBounds(80,230,540,40);
        title.setFont(new Font(
                "Arial",
                Font.BOLD,
                28));
        title.setForeground(
                new Color(0,100,50));
        panel.add(title);
        JLabel title2 = new JLabel(
                "Management System",
                SwingConstants.CENTER);
        title2.setBounds(80,270,540,40);
        title2.setFont(new Font(
                "Arial",
                Font.BOLD,
                28));
        title2.setForeground(
                new Color(0,100,50));
        panel.add(title2);
        // Tagline
        JLabel tagline = new JLabel(
                "Track • Manage • Improve Student Performance",
                SwingConstants.CENTER);
        tagline.setBounds(100,320,500,30);
        tagline.setFont(
                new Font("Arial",
                Font.ITALIC,
                16));
        tagline.setForeground(Color.DARK_GRAY);
        panel.add(tagline);
        // Button
        JButton start = new JButton("Get Started");
        start.setBounds(250,380,200,45);
        start.setFont(
                new Font("Arial",
                Font.BOLD,
                18));
        start.setBackground(
                new Color(0,120,60));
        start.setForeground(Color.WHITE);
        start.setFocusPainted(false);
        start.addActionListener(e -> {
    new Dashboard();   // Login page open karega
    dispose();         // Splash screen close karega
     });
        panel.add(start);
        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SplashScreen();
    }
}