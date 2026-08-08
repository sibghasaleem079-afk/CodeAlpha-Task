package src;
import javax.swing.*;
import java.awt.*;
public class RegistrationPage extends JFrame {
    JTextField usernameField;
    JPasswordField passwordField;
    JButton registerButton;
    public RegistrationPage() {
        setTitle("Hotel Reservation System - Registration");
        setSize(500,400);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240,248,255));
        mainPanel.setLayout(null);
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(70,40,350,300);
        JLabel title = new JLabel("CREATE ACCOUNT");
        title.setBounds(80,25,250,30);
        title.setFont(new Font("Arial",Font.BOLD,20));
        title.setForeground(new Color(25,118,210));
        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(40,90,100,25);
        usernameField = new JTextField();
        usernameField.setBounds(140,90,160,30);
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(40,140,100,25);
        passwordField = new JPasswordField();
        passwordField.setBounds(140,140,160,30);
        registerButton = new JButton("REGISTER");
        registerButton.setBounds(110,210,130,35);
        registerButton.setBackground(new Color(25,118,210));
        registerButton.setForeground(Color.WHITE);
        card.add(title);
        card.add(userLabel);
        card.add(usernameField);
        card.add(passLabel);
        card.add(passwordField);
        card.add(registerButton);
        mainPanel.add(card);
        add(mainPanel);
        registerButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password =
                    new String(passwordField.getPassword());
            if(username.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(
                     null,
                     "Please Fill All Fields"
                );
            }
            else{
                UserDAO userDAO = new UserDAO();
                userDAO.createUser(username,password);
                JOptionPane.showMessageDialog(
                    null,
                    "Registration Successful"
                );
                dispose();  }
        });
        setVisible(true);
    }
}