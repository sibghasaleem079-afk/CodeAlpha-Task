package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class ReservationManagement extends JFrame {
    JTextField bookingIdField, customerIdField, roomNoField;
    JTextField checkInField, checkOutField;
    JComboBox<String> statusBox;
    JTable table;
    DefaultTableModel model;
    ReservationDAO reservationDAO = new ReservationDAO();
    RoomDAO roomDAO = new RoomDAO();
    public ReservationManagement(){
        setTitle("Reservation Management");
        setSize(800,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        JLabel title = new JLabel("Room Reservation Management");
        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setBounds(250,20,350,30);
        JLabel bookingLabel = new JLabel("Booking ID:");
        bookingLabel.setBounds(40,80,100,25);
        bookingIdField = new JTextField();
        bookingIdField.setBounds(150,80,150,25);
        JLabel customerLabel = new JLabel("Customer ID:");
        customerLabel.setBounds(40,120,100,25);
        customerIdField = new JTextField();
        customerIdField.setBounds(150,120,150,25);
        JLabel roomLabel = new JLabel("Room No:");
        roomLabel.setBounds(40,160,100,25);
        roomNoField = new JTextField();
        roomNoField.setBounds(150,160,150,25);
        JLabel checkInLabel = new JLabel("Check In:");
        checkInLabel.setBounds(40,200,100,25);
        checkInField = new JTextField();
        checkInField.setBounds(150,200,150,25);
        JLabel checkOutLabel = new JLabel("Check Out:");
        checkOutLabel.setBounds(40,240,100,25);
        checkOutField = new JTextField();
        checkOutField.setBounds(150,240,150,25);
        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(40,280,100,25);
        statusBox = new JComboBox<>(
                new String[]{"Confirmed","Pending","Cancelled"}
        );
        statusBox.setBounds(150,280,150,25);
        JButton bookBtn = new JButton("Book Room");
        bookBtn.setBounds(150,330,130,35);
        model = new DefaultTableModel();
        model.addColumn("Booking ID");
        model.addColumn("Customer ID");
        model.addColumn("Room No");
        model.addColumn("Check In");
        model.addColumn("Check Out");
        model.addColumn("Status");
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(350,80,400,250);
        panel.add(title);
        panel.add(bookingLabel);
        panel.add(bookingIdField);
        panel.add(customerLabel);
        panel.add(customerIdField);
        panel.add(roomLabel);
        panel.add(roomNoField);
        panel.add(checkInLabel);
        panel.add(checkInField);
        panel.add(checkOutLabel);
        panel.add(checkOutField);
        panel.add(statusLabel);
        panel.add(statusBox);
        panel.add(bookBtn);
        panel.add(scroll);
        add(panel);
bookBtn.addActionListener(e -> {
    if(bookingIdField.getText().isEmpty() ||
       customerIdField.getText().isEmpty() ||
       roomNoField.getText().isEmpty() ||
       checkInField.getText().isEmpty() ||
       checkOutField.getText().isEmpty()){
        JOptionPane.showMessageDialog(null,
                "Please Fill All Fields");
        return;
    }
    CustomerDAO customerDAO = new CustomerDAO();
    if(!customerDAO.customerExists(customerIdField.getText())){
        JOptionPane.showMessageDialog(null,
                "Customer ID Not Found. Add Customer First");
        return;
    }
    if(reservationDAO.bookingExists(bookingIdField.getText())){
        JOptionPane.showMessageDialog(null,
                "Booking ID Already Exists");
        return;
    }
    if(!roomDAO.roomAvailable(roomNoField.getText())){
        JOptionPane.showMessageDialog(null,
                "Room Not Available");
        return;
    }
    model.addRow(new Object[]{
        bookingIdField.getText(),
        customerIdField.getText(),
         roomNoField.getText(),
        checkInField.getText(),
        checkOutField.getText(),
        statusBox.getSelectedItem()
    });
    reservationDAO.addReservation(
    bookingIdField.getText(),
    customerIdField.getText(),
    roomNoField.getText(),
    checkInField.getText(),
    checkOutField.getText(),
    statusBox.getSelectedItem().toString()
    );
    roomDAO.updateRoomStatus(
            roomNoField.getText(),
            "Booked"
    );
    JOptionPane.showMessageDialog(null,
            "Room Booked Successfully");
    bookingIdField.setText("");
    customerIdField.setText("");
    roomNoField.setText("");
    checkInField.setText("");
    checkOutField.setText("");
});
        setVisible(true); }
}