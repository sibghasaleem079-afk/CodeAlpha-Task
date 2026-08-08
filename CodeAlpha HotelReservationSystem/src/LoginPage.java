package src;
import javax.swing.*;
import java.awt.*;
public class LoginPage extends JFrame {
    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginButton;
    JButton registerButton;
    public LoginPage() {
        setTitle("Hotel Reservation System - Login");
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240,248,255));
        mainPanel.setLayout(null);
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(70,40,350,300);
        JLabel title = new JLabel("HOTEL RESERVATION");
        title.setBounds(60,25,250,30);
        title.setFont(new Font("Arial",Font.BOLD,20));
        title.setForeground(new Color(25,118,210));
        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(40,80,100,25);
        userLabel.setFont(new Font("Arial",Font.PLAIN,14));
        usernameField = new JTextField();
        usernameField.setBounds(140,80,160,30);
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(40,130,100,25);
        passLabel.setFont(new Font("Arial",Font.PLAIN,14));
        passwordField = new JPasswordField();
        passwordField.setBounds(140,130,160,30);
        loginButton = new JButton("LOGIN");
        loginButton.setBounds(120,200,110,35);
        loginButton.setBackground(new Color(25,118,210));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial",Font.BOLD,14));
        registerButton = new JButton("CREATE ACCOUNT");
        registerButton.setBounds(90,250,170,30);
        registerButton.setBackground(Color.WHITE);
        registerButton.setForeground(new Color(25,118,210));
        registerButton.setFont(new Font("Arial",Font.BOLD,12));
        card.add(title);
        card.add(userLabel);
        card.add(usernameField);
        card.add(passLabel);
        card.add(passwordField);
        card.add(loginButton);
        card.add(registerButton);
        mainPanel.add(card);
        add(mainPanel);
        loginButton.addActionListener(e -> {
    String username = usernameField.getText();
    String password = new String(passwordField.getPassword());
    UserDAO userDAO = new UserDAO();
        if(userDAO.login(username, password)){
        JOptionPane.showMessageDialog(
            null,
             "Login Successful"
        );
        new Dashboard();
        dispose();
    }
    else{
        JOptionPane.showMessageDialog(
            null,
            "Invalid Username or Password"
        ); }
});
        registerButton.addActionListener(e -> {
        new RegistrationPage();
});
        setVisible(true);}
}