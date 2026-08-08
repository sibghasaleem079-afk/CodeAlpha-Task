package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class RoomManagement extends JFrame {
    JTextField roomNoField, priceField;
    JComboBox<String> typeBox, statusBox;
    JTable table;
    DefaultTableModel model;
    RoomDAO roomDAO = new RoomDAO();
    public RoomManagement() {
        setTitle("Room Management");
        setSize(700,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        JLabel title = new JLabel("Room Management");
        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setBounds(250,20,250,30);
        JLabel roomLabel = new JLabel("Room No:");
        roomLabel.setBounds(40,80,100,25);
        roomNoField = new JTextField();
        roomNoField.setBounds(140,80,150,25);
        JLabel typeLabel = new JLabel("Room Type:");
        typeLabel.setBounds(40,120,100,25);
        typeBox = new JComboBox<>(
                new String[]{"Standard","Delux","Suite"}
        );
        typeBox.setBounds(140,120,150,25);
        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setBounds(40,160,100,25);
        priceField = new JTextField();
        priceField.setBounds(140,160,150,25);
        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(40,200,100,25);
        statusBox = new JComboBox<>(
                new String[]{"Available","Booked"}
        );
        statusBox.setBounds(140,200,150,25);
        JButton addBtn = new JButton("Add Room");
        addBtn.setBounds(140,250,120,35);
        model = new DefaultTableModel();
        model.addColumn("Room No");
        model.addColumn("Type");
        model.addColumn("Price");
        model.addColumn("Status");
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(330,80,320,250);
        panel.add(title);
        panel.add(roomLabel);
        panel.add(roomNoField);
        panel.add(typeLabel);
        panel.add(typeBox);
        panel.add(priceLabel);
        panel.add(priceField);
        panel.add(statusLabel);
        panel.add(statusBox);
        panel.add(addBtn);
        panel.add(scroll);
        add(panel);
    addBtn.addActionListener(e -> {
    if(roomNoField.getText().isEmpty() ||
       priceField.getText().isEmpty()){
        JOptionPane.showMessageDialog(null,
                "Please Fill All Fields");
        return;
    }
    model.addRow(new Object[]{
            roomNoField.getText(),
            typeBox.getSelectedItem(),
            priceField.getText(),
            statusBox.getSelectedItem()
    });
    roomDAO.addRoom(
            roomNoField.getText(),
            typeBox.getSelectedItem().toString(),
            priceField.getText(),
            statusBox.getSelectedItem().toString()
    );
    JOptionPane.showMessageDialog(null,
            "Room Added Successfully");
    roomNoField.setText("");
    priceField.setText("");
});
        setVisible(true);
  }
}