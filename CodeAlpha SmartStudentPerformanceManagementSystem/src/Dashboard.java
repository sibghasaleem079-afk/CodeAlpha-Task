import javax.swing.*;
import java.awt.*;
public class Dashboard extends JFrame {
    Dashboard() {
        setTitle("Smart Student Performance Management System");
        setSize(900,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        // Main Background
     JPanel mainPanel = new JPanel();
        mainPanel.setBounds(0,0,900,600);
        mainPanel.setBackground(new Color(245,255,245));
        mainPanel.setLayout(null);
        // Sidebar
     JPanel sidebar = new JPanel();
        sidebar.setBounds(0,0,220,600);
        sidebar.setBackground(new Color(0,100,50));
        sidebar.setLayout(null);
        // App Name
    JLabel name = new JLabel(
            "SSPMS",
             SwingConstants.CENTER
        );
    name.setBounds(20,140,180,40);
    name.setForeground(Color.WHITE);
    name.setFont(
            new Font("Arial",
            Font.BOLD,
             25)
        );
     sidebar.add(name);
        // Sidebar Buttons
String[] buttons = {
    "Student Profile",
    "Course Management",
    "Performance Analysis",
    "Score Analysis",
    "Summary Report"
};
    int y = 210;
for(String text : buttons) {
    JButton btn = new JButton(text);
    btn.setBounds(25,y,170,40);
    btn.setFont(
     new Font("Arial",
    Font.BOLD,
     14)
    );
    btn.setBackground(Color.WHITE);
    btn.setForeground(
        new Color(0,100,50)
    );
    btn.setFocusPainted(false);
if(text.equals("Student Profile")) {
    btn.addActionListener(e -> {
     new StudentProfile();
    });}
if(text.equals("Course Management")) {
    btn.addActionListener(e -> {
    new CourseManagement();
    });
}
if(text.equals("Performance Analysis")){
    btn.addActionListener(e -> {
        new PerformanceAnalysis();
    });
}
if(text.equals("Score Analysis")){
    btn.addActionListener(e -> {
        new ScoreAnalysis ();
    });
}
if(text.equals("Summary Report")){
    btn.addActionListener(e -> {
        new SummaryReport();
    });
}
sidebar.add(btn);
 y += 50;
}
        // Header
 JLabel welcome = new JLabel(
     " Welcome to the dashboard   ",
 SwingConstants.CENTER
);
welcome.setBounds(260,150,550,50);
welcome.setFont(
        new Font("Arial",
        Font.BOLD,
        25)
);
welcome.setForeground(
        new Color(0,100,50)
);
mainPanel.add(welcome);
mainPanel.add(sidebar);
add(mainPanel);
setVisible(true);
}
    public static void main(String[] args) {
        new Dashboard();
 }
}
