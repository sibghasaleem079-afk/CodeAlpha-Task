import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;


    public LoginPage() {


        setTitle("Stock Trading Platform - Login");

        setSize(900,600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        // Background

        ImageIcon bgIcon = new ImageIcon("Images/login_bg.jpg");

        JLabel background = new JLabel(bgIcon);

        background.setLayout(null);



        // Dark Card Panel

        JPanel card = new JPanel();

        card.setLayout(null);

        card.setBackground(new Color(15,23,42,220));

        card.setBounds(270,80,360,430);


        background.add(card);



        // Logo

        ImageIcon logoIcon = new ImageIcon("Images/logo.png");

        Image logoImg = logoIcon.getImage()
                .getScaledInstance(120,120,Image.SCALE_SMOOTH);


        JLabel logo = new JLabel(new ImageIcon(logoImg));

        logo.setBounds(120,10,120,120);

        card.add(logo);



        // Heading

        JLabel title = new JLabel("STOCK TRADING");

        title.setBounds(70,135,250,35);

        title.setFont(new Font("Arial",Font.BOLD,24));

        title.setForeground(Color.WHITE);

        card.add(title);



        JLabel title2 = new JLabel("PLATFORM");

        title2.setBounds(120,165,200,35);

        title2.setFont(new Font("Arial",Font.BOLD,24));

        title2.setForeground(new Color(34,197,94));

        card.add(title2);



        JLabel sub = new JLabel("Trade Smart. Invest Better.");

        sub.setBounds(75,205,250,25);

        sub.setForeground(Color.LIGHT_GRAY);

        card.add(sub);



        // Username

        JLabel user = new JLabel("Username");

        user.setBounds(50,245,100,25);

        user.setForeground(Color.WHITE);

        card.add(user);



        usernameField = new JTextField();

        usernameField.setBounds(50,270,260,30);

        card.add(usernameField);



        // Password

        JLabel pass = new JLabel("Password");

        pass.setBounds(50,310,100,25);

        pass.setForeground(Color.WHITE);

        card.add(pass);



        passwordField = new JPasswordField();

        passwordField.setBounds(50,335,260,30);

        card.add(passwordField);



        // Login Button

        JButton loginBtn = new JButton("Login");

        loginBtn.setBounds(55,380,120,40);
        loginBtn.setFont(new Font("Arial",Font.BOLD,14));

        loginBtn.setBackground(new Color(34,197,94));

        loginBtn.setForeground(Color.WHITE);


        ImageIcon loginIcon = new ImageIcon("Images/login.png");

        Image loginImg = loginIcon.getImage()
        .getScaledInstance(22,22,Image.SCALE_SMOOTH);

        loginBtn.setIcon(new ImageIcon(loginImg));


        card.add(loginBtn);

        loginBtn.addActionListener(e -> {

    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword());

    LoginDAO dao = new LoginDAO();

    if (dao.checkLogin(username, password)) {

        JOptionPane.showMessageDialog(
                null,
                "Login Successful!"
        );

        dispose();

        new Dashboard();

    } else {

        JOptionPane.showMessageDialog(
                null,
                "Invalid Username or Password!"
        );

    }

});


        // Register Button

        JButton registerBtn = new JButton("Register");

       registerBtn.setBounds(190,380,120,40);
registerBtn.setFont(new Font("Arial",Font.BOLD,14));

        registerBtn.setBackground(new Color(34,197,94));

        registerBtn.setForeground(Color.WHITE);


        ImageIcon registerIcon = new ImageIcon("Images/register.png");

Image registerImg = registerIcon.getImage()
        .getScaledInstance(22,22,Image.SCALE_SMOOTH);

registerBtn.setIcon(new ImageIcon(registerImg));


        card.add(registerBtn);
        registerBtn.addActionListener(e -> {

    dispose();

    new RegisterPage();

});
     
        loginBtn.setFocusPainted(false);
registerBtn.setFocusPainted(false);


        add(background);


        setVisible(true);

    }

}