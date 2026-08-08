import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;
public class StudentProfile extends JFrame {
   JTextField idField, nameField, departmentField, semesterField, emailField, totalMarksField, gradeField;
    JTable table;
    DefaultTableModel model;
    String fileName = "studentProfile.txt";
    StudentProfile(){
        setTitle("Student Profile Management");
        setSize(900,600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JLabel title = new JLabel(
                "Student Profile Management",
                SwingConstants.CENTER
        );
        title.setBounds(200,20,500,40);
        title.setFont(new Font("Arial",Font.BOLD,25));
        title.setForeground(new Color(0,100,50));
        add(title);
        // Student ID
        JLabel id = new JLabel("Student ID:");
        id.setBounds(40,90,100,25);
        add(id);
        idField = new JTextField();
        idField.setBounds(150,90,150,25);
        add(idField);
        // Name
        JLabel name = new JLabel("Name:");
        name.setBounds(40,130,100,25);
        add(name);
        nameField = new JTextField();
        nameField.setBounds(150,130,150,25);
        add(nameField);
        // Department
JLabel department = new JLabel("Department:");
department.setBounds(350,90,100,25);
add(department);
departmentField = new JTextField();
departmentField.setBounds(450,90,150,25);
add(departmentField);
// Semester
JLabel semester = new JLabel("Semester:");
semester.setBounds(350,130,100,25);
add(semester);
semesterField = new JTextField();
semesterField.setBounds(450,130,150,25);
add(semesterField);
// Email
JLabel email = new JLabel("Email:");
email.setBounds(40,170,100,25);
add(email);
emailField = new JTextField();
emailField.setBounds(150,170,150,25);
add(emailField);
        // Table
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Department");
        model.addColumn("Semester");
        model.addColumn("Email");
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(40,280,800,200);
        add(sp);
        // Add Button
        JButton addBtn = new JButton("Add Profile");
        addBtn.setBounds(350,210,120,30);
        add(addBtn);
        addBtn.addActionListener(e -> {
            String idValue = idField.getText();
            String nameValue = nameField.getText();
            String departmentValue = departmentField.getText();
            String semesterValue = semesterField.getText();
           String emailValue = emailField.getText();
            model.addRow(new Object[]{
              idValue,
              nameValue,
              departmentValue,
              semesterValue,
              emailValue,
});
             saveData();
            clearFields();
        });
        // Clear Button
        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(490,210,100,30);
        add(clearBtn);
        clearBtn.addActionListener(e -> {
            clearFields();
        });
        // Update Button
JButton updateBtn = new JButton("Update");
updateBtn.setBounds(610,210,100,30);
add(updateBtn);
// Delete Button
JButton deleteBtn = new JButton("Delete");
deleteBtn.setBounds(720,210,100,30);
add(deleteBtn);
deleteBtn.addActionListener(e -> {
    int row = table.getSelectedRow();
    if(row >= 0){
        model.removeRow(row);
    }
    else{
        JOptionPane.showMessageDialog(
                null,
                "Please select a student record"
        );
    }
});
updateBtn.addActionListener(e -> {
    int row = table.getSelectedRow();
    if(row >= 0){
        model.setValueAt(idField.getText(), row, 0);
        model.setValueAt(nameField.getText(), row, 1);
        model.setValueAt(departmentField.getText(), row, 2);
        model.setValueAt(semesterField.getText(), row, 3);
       model.setValueAt(emailField.getText(), row, 4);
       model.setValueAt(totalMarksField.getText(), row, 5);
        model.setValueAt(gradeField.getText(), row, 6);
    }
});
         loadData();
        setVisible(true);
    }
    // Clear Function
   public void clearFields(){
    idField.setText("");
    nameField.setText("");
    departmentField.setText("");
    semesterField.setText("");
    emailField.setText("");
    totalMarksField.setText("");
    gradeField.setText("");
}
    public void saveData(){
    try{
        FileWriter fw = new FileWriter(fileName);
        for(int i = 0; i < model.getRowCount(); i++){
            for(int j = 0; j < model.getColumnCount(); j++){
                fw.write(model.getValueAt(i,j).toString());
                if(j < model.getColumnCount()-1){
                    fw.write(",");
                }
            }
            fw.write("\n");
        }
        fw.close();
    }
    catch(Exception e){
        JOptionPane.showMessageDialog(
                null,
                "Data Save Error"
        );
    }
}
public void loadData(){
    try{
        File file = new File(fileName);
        if(!file.exists()){
            return;
        }
        Scanner sc = new Scanner(file);
        while(sc.hasNextLine()){
            String line = sc.nextLine();
            String data[] = line.split(",");
            model.addRow(data);
        }
        sc.close();
    }
    catch(Exception e){
        JOptionPane.showMessageDialog(
                null,
                "Data Load Error"
        );
    }
}
    public static void main(String[] args){
        new StudentProfile();
    }
}