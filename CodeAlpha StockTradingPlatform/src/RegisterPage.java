import javax.swing.*;

import java.awt.*;

public class RegisterPage extends JFrame {


    JTextField nameField;
    JTextField usernameField;
    JTextField emailField;
    JTextField balanceField;

    JPasswordField passwordField;
    JPasswordField confirmPasswordField;



    public RegisterPage() {


        setTitle("Create Account - Stock Trading Platform");

        setSize(900,600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        // Background

        ImageIcon bgIcon = new ImageIcon("Images/login_bg.jpg");

        Image bgImage = bgIcon.getImage()
                .getScaledInstance(900,600,Image.SCALE_SMOOTH);


        JLabel background = new JLabel(new ImageIcon(bgImage));

        background.setLayout(null);



        // Card

        JPanel card = new JPanel();

        card.setLayout(null);

        card.setBackground(new Color(15,23,42,220));

        card.setBounds(250,40,400,520);


        background.add(card);



        // Logo

        ImageIcon logoIcon = new ImageIcon("Images/logo.png");

        Image logoImg = logoIcon.getImage()
                .getScaledInstance(90,90,Image.SCALE_SMOOTH);


        JLabel logo = new JLabel(new ImageIcon(logoImg));

        logo.setBounds(155,10,90,90);


        card.add(logo);



        // Title

        JLabel title = new JLabel("CREATE ACCOUNT");

        title.setBounds(80,105,250,35);

        title.setFont(new Font("Arial",Font.BOLD,24));

        title.setForeground(Color.WHITE);


        card.add(title);



        // Fields

        JLabel name = new JLabel("Full Name");

        name.setBounds(40,155,120,25);

        name.setForeground(Color.WHITE);

        card.add(name);


        nameField = new JTextField();

        nameField.setBounds(40,180,320,30);

        card.add(nameField);




        JLabel userLabel = new JLabel("Username");

        userLabel.setBounds(40,215,120,25);

        userLabel.setForeground(Color.WHITE);

        card.add(userLabel);


        usernameField = new JTextField();

        usernameField.setBounds(40,240,320,30);

        card.add(usernameField);




        JLabel emailLabel = new JLabel("Email");

        emailLabel.setBounds(40,275,120,25);

        emailLabel.setForeground(Color.WHITE);

        card.add(emailLabel);


        emailField = new JTextField();

        emailField.setBounds(40,300,320,30);

       card.add(emailField);




        JLabel pass = new JLabel("Password");

        pass.setBounds(40,335,120,25);

        pass.setForeground(Color.WHITE);

        card.add(pass);


        passwordField = new JPasswordField();

        passwordField.setBounds(40,360,150,30);

        card.add(passwordField);



        JLabel confirm = new JLabel("Confirm");

        confirm.setBounds(210,335,120,25);

        confirm.setForeground(Color.WHITE);

        card.add(confirm);


        confirmPasswordField = new JPasswordField();

        confirmPasswordField.setBounds(210,360,150,30);

        card.add(confirmPasswordField);




        // Register Button

        JButton register = new JButton("Register");

        register.setBounds(80,420,120,40);

        register.setBackground(new Color(34,197,94));

        register.setForeground(Color.WHITE);

        register.setFocusPainted(false);


        card.add(register);
        
     register.addActionListener(e -> {

String fullname = nameField.getText();

String username = usernameField.getText();

String email = emailField.getText();

String password = new String(passwordField.getPassword());

String confirmPassword = new String(confirmPasswordField.getPassword());



    if(!password.equals(confirmPassword)){


        JOptionPane.showMessageDialog(
                null,
                "Password does not match!"
        );

        return;

    }



    try{


       User user = new User(
        "U" + System.currentTimeMillis(),
        fullname,
        username,
        email,
        password,
        10000
);



        UserDAO dao = new UserDAO();


        dao.registerUser(user);



        JOptionPane.showMessageDialog(
                null,
                "Registration Successful!"
        );



        dispose();

        new LoginPage();



    }
    catch(Exception ex){


        JOptionPane.showMessageDialog(
                null,
                "Error: " + ex.getMessage()
        );


    }



});






        // Back Button

        JButton back = new JButton("Back");

        back.setBounds(220,420,120,40);

        back.setBackground(Color.GRAY);

        back.setForeground(Color.WHITE);

        back.setFocusPainted(false);


        card.add(back);
        back.addActionListener(e -> {

    dispose();

    new LoginPage();

});



        add(background);


        setVisible(true);


    }

}