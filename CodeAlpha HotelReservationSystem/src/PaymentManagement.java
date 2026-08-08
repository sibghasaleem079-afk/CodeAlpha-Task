package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class PaymentManagement extends JFrame {
    JTextField paymentIdField, bookingIdField, customerIdField, amountField;
    JComboBox<String> methodBox, statusBox;
    JTable table;
    DefaultTableModel model;
    PaymentDAO paymentDAO = new PaymentDAO();
    public PaymentManagement(){
        setTitle("Payment Management");
        setSize(800,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        JLabel title = new JLabel("Payment Management");
        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setBounds(260,20,300,30);
        JLabel paymentLabel = new JLabel("Payment ID:");
        paymentLabel.setBounds(40,80,100,25);
        paymentIdField = new JTextField();
        paymentIdField.setBounds(150,80,150,25);
        JLabel bookingLabel = new JLabel("Booking ID:");
        bookingLabel.setBounds(40,120,100,25);
        bookingIdField = new JTextField();
        bookingIdField.setBounds(150,120,150,25);
        JLabel customerLabel = new JLabel("Customer ID:");
        customerLabel.setBounds(40,160,100,25);
        customerIdField = new JTextField();
        customerIdField.setBounds(150,160,150,25);
        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(40,200,100,25);
        amountField = new JTextField();
        amountField.setBounds(150,200,150,25);
        JLabel methodLabel = new JLabel("Method:");
        methodLabel.setBounds(40,240,100,25);
        methodBox = new JComboBox<>(
                new String[]{"Cash","Card","Online"}
        );
        methodBox.setBounds(150,240,150,25);
        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(40,280,100,25);
        statusBox = new JComboBox<>(
                new String[]{"Paid","Pending"}
        );
        statusBox.setBounds(150,280,150,25);
        JButton payBtn = new JButton("Add Payment");
        payBtn.setBounds(150,330,130,35);
        model = new DefaultTableModel();
        model.addColumn("Payment ID");
        model.addColumn("Booking ID");
        model.addColumn("Customer ID");
        model.addColumn("Amount");
        model.addColumn("Method");
        model.addColumn("Status");
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(350,80,400,250);
        panel.add(title);
        panel.add(paymentLabel);
        panel.add(paymentIdField);
        panel.add(bookingLabel);
        panel.add(bookingIdField);
        panel.add(customerLabel);
        panel.add(customerIdField);
        panel.add(amountLabel);
        panel.add(amountField);
        panel.add(methodLabel);
        panel.add(methodBox);
        panel.add(statusLabel);
        panel.add(statusBox);
        panel.add(payBtn);
        panel.add(scroll);
        add(panel);
     payBtn.addActionListener(e -> {
    if(paymentIdField.getText().isEmpty() ||
       bookingIdField.getText().isEmpty() ||
       customerIdField.getText().isEmpty() ||
       amountField.getText().isEmpty()){
        JOptionPane.showMessageDialog(null,
                "Please Fill All Fields");
        return;
    }
    model.addRow(new Object[]{
        paymentIdField.getText(),
        bookingIdField.getText(),
        customerIdField.getText(),
        amountField.getText(),
        methodBox.getSelectedItem(),
         statusBox.getSelectedItem()
    });
    paymentDAO.addPayment(
        paymentIdField.getText(),
        bookingIdField.getText(),
        customerIdField.getText(),
         amountField.getText(),
         methodBox.getSelectedItem().toString(),
         statusBox.getSelectedItem().toString()
    );
    JOptionPane.showMessageDialog(null,
            "Payment Added Successfully");
    paymentIdField.setText("");
    bookingIdField.setText("");
    customerIdField.setText("");
    amountField.setText("");
});
        setVisible(true);
    }
}