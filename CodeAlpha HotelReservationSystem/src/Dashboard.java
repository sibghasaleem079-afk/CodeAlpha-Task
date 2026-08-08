package src;
import javax.swing.*;
import java.awt.*;
public class Dashboard extends JFrame {
JButton roomBtn, searchBtn, bookBtn, cancelBtn, historyBtn, paymentBtn, exitBtn ,  customerBtn;;
 JLabel customerCountLabel;
JLabel roomCountLabel;
JLabel bookingCountLabel;
JLabel revenueLabel;
     public Dashboard() {
        setTitle("Hotel Reservation System - Dashboard");
        setSize(750,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240,248,255));
        JPanel header = new JPanel();
        header.setBackground(new Color(25,118,210));
        header.setPreferredSize(new Dimension(750,80));
        JLabel title = new JLabel("🏨 Hotel Reservation System Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial",Font.BOLD,24));
        header.add(title);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4,2,20,20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40,80,40,80));
        buttonPanel.setBackground(Color.WHITE);
        customerBtn = new JButton("Customer Management");
        roomBtn = new JButton("Room Management");
        searchBtn = new JButton("Search Room");
        bookBtn = new JButton("Reservation Management");
        cancelBtn = new JButton("Cancel Reservation");
        historyBtn = new JButton("Booking History");
        paymentBtn = new JButton("Payment Management");
        exitBtn = new JButton("Exit");
        JButton buttons[] = {
            customerBtn,
            roomBtn,
            searchBtn,
            bookBtn,
            cancelBtn,
            historyBtn,
            paymentBtn,
            exitBtn
        };
        for(JButton btn : buttons){
            btn.setFont(new Font("Arial",Font.BOLD,14));
            btn.setBackground(new Color(25,118,210));
            btn.setForeground(Color.WHITE);

        }
        buttonPanel.add(customerBtn);
        buttonPanel.add(roomBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(bookBtn);
        buttonPanel.add(cancelBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(paymentBtn);
        buttonPanel.add(exitBtn);
        mainPanel.add(header,BorderLayout.NORTH);
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new GridLayout(1,4,15,15));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(
        BorderFactory.createEmptyBorder(15,30,15,30));
        DashboardDAO dao = new DashboardDAO();
        customerCountLabel = new JLabel(
        "Customers: " + dao.getTotalCustomers(),
        JLabel.CENTER);
        roomCountLabel = new JLabel(
        "Rooms: " + dao.getTotalRooms(),
        JLabel.CENTER);
         bookingCountLabel = new JLabel(
        "Bookings: " + dao.getTotalBookings(),
        JLabel.CENTER);
        revenueLabel = new JLabel(
        "Revenue: " + dao.getTotalRevenue(),
        JLabel.CENTER);
        JLabel cards[] = {
        customerCountLabel,
        roomCountLabel,
        bookingCountLabel,
        revenueLabel};
        for(JLabel card : cards){
        card.setFont(
        new Font("Arial",Font.BOLD,15)
    );
        card.setOpaque(true);
        card.setBackground(new Color(240,248,255));
         cardPanel.add(card);
}
        mainPanel.add(cardPanel,BorderLayout.CENTER);
        mainPanel.add(buttonPanel,BorderLayout.SOUTH);
        add(mainPanel);
        searchBtn.addActionListener(e -> {
        new SearchRoom();
});
        paymentBtn.addActionListener(e -> {
        new PaymentManagement();
});
        cancelBtn.addActionListener(e -> {
        new CancelReservation();
});
        historyBtn.addActionListener(e -> {
        new BookingHistory();
});
        bookBtn.addActionListener(e -> {
        new ReservationManagement();
});
        customerBtn.addActionListener(e -> {
        new CustomerManagement();
});
        roomBtn.addActionListener(e -> {
         new RoomManagement();
});
        exitBtn.addActionListener(e -> {
        System.exit(0);
        });
        setVisible(true);
    }
}