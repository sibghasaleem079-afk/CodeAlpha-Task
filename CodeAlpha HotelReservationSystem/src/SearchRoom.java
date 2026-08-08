package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import org.bson.Document;
import java.util.ArrayList;
public class SearchRoom extends JFrame {
    JTable table;
    DefaultTableModel model;
    public void loadRooms(){
    RoomDAO dao = new RoomDAO();
    ArrayList<Document> rooms =
            dao.getAvailableRooms();
    for(Document room : rooms){
        model.addRow(new Object[]{
                room.getString("roomNo"),
                room.getString("type"),
                room.getString("price"),
                room.getString("status")
        });}
}
    public SearchRoom(){
        setTitle("Search Available Rooms");
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        JLabel title = new JLabel(
                "Available Rooms",
                JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        model = new DefaultTableModel();
        model.addColumn("Room No");
        model.addColumn("Type");
        model.addColumn("Price");
        model.addColumn("Status");
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        panel.add(title, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        add(panel);
        loadRooms();
        setVisible(true); }
}