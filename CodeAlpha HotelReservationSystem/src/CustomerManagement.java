package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class CustomerManagement extends JFrame {
    JTextField customeridField, nameField, phoneField, emailField, addressField;
    JTable table;
    DefaultTableModel model;
    CustomerDAO customerDAO = new CustomerDAO();
    public CustomerManagement(){
        setTitle("Customer Management");
        setSize(750,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        JLabel title = new JLabel("Customer Management");
        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setBounds(250,20,300,30);
        JLabel idLabel = new JLabel("Customer ID:");
        idLabel.setBounds(40,80,100,25);
       customeridField = new JTextField();
        customeridField.setBounds(150,80,150,25);
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(40,120,100,25);
        nameField = new JTextField();
        nameField.setBounds(150,120,150,25);
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(40,160,100,25);
        phoneField = new JTextField();
        phoneField.setBounds(150,160,150,25);
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40,200,100,25);
        emailField = new JTextField();
        emailField.setBounds(150,200,150,25);
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(40,240,100,25);
        addressField = new JTextField();
        addressField.setBounds(150,240,150,25);
        JButton addBtn = new JButton("Add Customer");
        addBtn.setBounds(150,290,140,35);
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Phone");
        model.addColumn("Email");
        model.addColumn("Address");
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(340,80,360,250);
        panel.add(title);
        panel.add(idLabel);
        panel.add(customeridField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(phoneLabel);
        panel.add(phoneField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(addressLabel);
        panel.add(addressField);
        panel.add(addBtn);
        panel.add(scroll);
        add(panel);
        addBtn.addActionListener(e -> {
    if(customeridField.getText().isEmpty() ||
       nameField.getText().isEmpty() ||
       phoneField.getText().isEmpty() ||
       emailField.getText().isEmpty() ||
       addressField.getText().isEmpty()){
        JOptionPane.showMessageDialog(null,
            "Please Fill All Fields");
        return;
    }
    if(customerDAO.customerExists(customeridField.getText())){
    JOptionPane.showMessageDialog(null,
            "Customer ID Already Exists");
    return;
}
    model.addRow(new Object[]{
    customeridField.getText(),
    nameField.getText(),
    phoneField.getText(),
     emailField.getText(),
     addressField.getText()
    });
    customerDAO.addCustomer(
    customeridField.getText(),
    nameField.getText(),
     phoneField.getText(),
    emailField.getText(),
     addressField.getText()
    );
    JOptionPane.showMessageDialog(null,
         "Customer Added Successfully");
    customeridField.setText("");
    nameField.setText("");
    phoneField.setText("");
    emailField.setText("");
    addressField.setText("");
});
        setVisible(true);
    }
}