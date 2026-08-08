import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {
    public SplashScreen() {
        setTitle("Stock Trading Platform");
        setSize(900,600);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        // Background Image

        ImageIcon image = new ImageIcon("Images/splash.jpg");

        Image img = image.getImage()
                .getScaledInstance(900,600,Image.SCALE_SMOOTH);


        JLabel background = new JLabel(new ImageIcon(img));

        background.setLayout(null);



        // Transparent Dark Panel

       JPanel panel = new JPanel();

       panel.setLayout(null);

       panel.setBackground(new Color(15,23,42,190));

       panel.setBounds(220,60,460,470);
 
       panel.setOpaque(true);


        background.add(panel);



        // Logo

        ImageIcon logoIcon = new ImageIcon("Images/logo.png");

        Image logoImage = logoIcon.getImage()
                .getScaledInstance(150,150,Image.SCALE_SMOOTH);


        JLabel logo = new JLabel(new ImageIcon(logoImage));

        logo.setBounds(155,40,150,150);


        panel.add(logo);



        // Main Heading

        JLabel title = new JLabel("STOCK TRADING");

        title.setBounds(30,210,400,45);

        title.setHorizontalAlignment(JLabel.CENTER);

        title.setFont(new Font("Arial",Font.BOLD,35));

        title.setForeground(Color.WHITE);


        panel.add(title);



        JLabel title2 = new JLabel("PLATFORM");


        title2.setBounds(80,255,300,40);

        title2.setHorizontalAlignment(JLabel.CENTER);

        title2.setFont(new Font("Arial",Font.BOLD,30));

        title2.setForeground(new Color(34,197,94));


        panel.add(title2);



        // Tagline


        JLabel tagline = new JLabel("Trade Smart. Invest Better.");

        tagline.setBounds(30,320,400,30);

        tagline.setHorizontalAlignment(JLabel.CENTER);

        tagline.setFont(new Font("Arial",Font.PLAIN,18));

        tagline.setForeground(Color.WHITE);


        panel.add(tagline);



        // Progress Bar

        JProgressBar progress = new JProgressBar();

        progress.setBounds(80,390,300,20);

        progress.setValue(0);

        progress.setStringPainted(true);


        panel.add(progress);



        add(background);


        setVisible(true);



        // Progress Animation

        Timer timer = new Timer(30,null);


        timer.addActionListener(e -> {

            int value = progress.getValue();

            if(value < 100){

                progress.setValue(value+2);

            }

            else{

                timer.stop();

                dispose();

                new LoginPage();

            }

        });


        timer.start();


    }

}