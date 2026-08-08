package src;
import javax.swing.*;
import java.awt.*;
public class CancelReservation extends JFrame {
    JTextField bookingIdField;
    JButton cancelBtn;
    ReservationDAO reservationDAO = new ReservationDAO();
    public CancelReservation(){
        setTitle("Cancel Reservation");
        setSize(450,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        JLabel title = new JLabel("Cancel Reservation");
        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setBounds(120,30,250,30);
        JLabel idLabel = new JLabel("Booking ID:");
        idLabel.setBounds(50,100,100,25);
        bookingIdField = new JTextField();
        bookingIdField.setBounds(150,100,180,25);
        cancelBtn = new JButton("Cancel Booking");
        cancelBtn.setBounds(150,160,150,35);
        panel.add(title);
        panel.add(idLabel);
        panel.add(bookingIdField);
        panel.add(cancelBtn);
        add(panel);
        cancelBtn.addActionListener(e -> {
        String bookingId = bookingIdField.getText();
            if(bookingId.isEmpty()){
                JOptionPane.showMessageDialog(null,
                    "Enter Booking ID");
                return; }
            boolean cancelled =
                 reservationDAO.cancelReservation(bookingId);
            if(cancelled){
                String roomNo =
                    reservationDAO.getRoomNoByBookingId(bookingId);
                if(roomNo != null){
                    RoomDAO roomDAO = new RoomDAO();
                    roomDAO.updateRoomStatus(
                     roomNo,
                    "Available");
                }
                JOptionPane.showMessageDialog(null,
                     "Reservation Cancelled Successfully"); }
            else{
                JOptionPane.showMessageDialog(null,
                     "Booking ID Not Found");
            }
            bookingIdField.setText("");
        });
        setVisible(true); }
}