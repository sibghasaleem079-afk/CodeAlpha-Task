package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import org.bson.Document;
import java.util.ArrayList;
public class BookingHistory extends JFrame {
    JTable table;
    DefaultTableModel model;
    public void loadBookingHistory(){
    ReservationDAO dao = new ReservationDAO();
    ArrayList<Document> reservations =
         dao.getAllReservations();
    for(Document doc : reservations){
        model.addRow(new Object[]{
            doc.getString("bookingId"),
            doc.getString("customerId"),
            doc.getString("roomNo"),
            doc.getString("checkIn"),
            doc.getString("checkOut"),
            doc.getString("status")
        }); }
}
    public BookingHistory(){
        setTitle("Booking History");
        setSize(750,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        JLabel title = new JLabel("Booking History", JLabel.CENTER);
        title.setFont(new Font("Arial",Font.BOLD,24));
        title.setBorder(
        BorderFactory.createEmptyBorder(20,0,20,0)
        );
        model = new DefaultTableModel();
        model.addColumn("Booking ID");
        model.addColumn("Customer ID");
        model.addColumn("Room No");
        model.addColumn("Check In");
        model.addColumn("Check Out");
        model.addColumn("Status");
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        panel.add(title,BorderLayout.NORTH);
        panel.add(scroll,BorderLayout.CENTER);
        add(panel);
        loadBookingHistory();
        setVisible(true); }
}