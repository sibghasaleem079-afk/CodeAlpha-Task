import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
public class CourseManagement extends JFrame {
        JTextField idField, nameField, AssignmentField, QuizField, MidtermField, FinalExamField  , codeField , creditField;
        JComboBox<String> courseBox;
        JTable table;
        DefaultTableModel model;
        String fileName = "courseManagement.txt";
        CourseManagement(){
        setTitle("Course Management");
        setSize(900,600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JLabel title = new JLabel(
                "Course Performance Management",
                SwingConstants.CENTER
        );
        title.setBounds(180,20,550,40);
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
        // Student Name
        JLabel name = new JLabel("Student Name:");
        name.setBounds(40,130,100,25);
        add(name);
        nameField = new JTextField();
        nameField.setBounds(150,130,150,25);
        add(nameField);
        // Course
        JLabel course = new JLabel("Course:");
        course.setBounds(350,90,100,25);
        add(course);
        courseBox = new JComboBox<>(
                new String[]{
                        "Chemistry",
                        "Physics",
                        "Mathematics",
                        "Programming Fundamentals",
                        "Database"    }
        );
       courseBox.setBounds(450,90,180,25);
        add(courseBox);
       JLabel code = new JLabel("Course Code:");
       code.setBounds(350,130,100,25);
       add(code);
       codeField = new JTextField();
       codeField.setBounds(450,130,150,25);
       add(codeField);
       JLabel credit = new JLabel("Credit Hours:");
       credit.setBounds(40,180,100,25);
       add(credit);
       creditField = new JTextField();
       creditField.setBounds(150,180,150,25);
        add(creditField);
        // Test Fields
        JLabel Assignment = new JLabel("Assignment:");
        Assignment.setBounds(350,180,100,25);
        add(Assignment);
        AssignmentField = new JTextField();
        AssignmentField.setBounds(450,180,100,25);
        add(AssignmentField);
        JLabel Quiz = new JLabel("Quiz:");
        Quiz.setBounds(40,230,100,25);
        add(Quiz);
        QuizField = new JTextField();
        QuizField.setBounds(150,230,100,25);
        add(QuizField);
        JLabel Midterm = new JLabel("Midterm:");
        Midterm.setBounds(350,230,100,25);
        add(Midterm);
        MidtermField = new JTextField();
        MidtermField.setBounds(450,230,100,25);
        add(MidtermField);
        JLabel FinalExam = new JLabel("Final Exam");
        FinalExam.setBounds(40,280,100,25);
        add(FinalExam);
        FinalExamField = new JTextField();
        FinalExamField.setBounds(150,280,100,25);
        add(FinalExamField);
        JButton addBtn = new JButton("Add Result");
        addBtn.setBounds(350,280,120,30);
        add(addBtn);
        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(490,280,100,30);
        add(clearBtn);
        clearBtn.addActionListener(e -> {
        clearFields();
        });
        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(610,280,100,30);
        add(updateBtn);
        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(720,280,100,30);
        add(deleteBtn);
        // Table
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Course");
        model.addColumn("Assignment");
        model.addColumn("Quiz");
        model.addColumn("Midterm");
        model.addColumn("FinalExam");
        model.addColumn("Code");
        model.addColumn("Credit");
        model.addColumn("Total");
        model.addColumn("Grade");
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(30,340,830,200);
        add(sp);
        // Ab ActionListener yahan
       addBtn.addActionListener(e -> {
       int marks1 = Integer.parseInt(AssignmentField.getText());
       int marks2 = Integer.parseInt(QuizField.getText());
       int marks3 = Integer.parseInt(MidtermField.getText());
       int assignmentMarks = Integer.parseInt(FinalExamField.getText());
       int total = marks1 + marks2 + marks3 + assignmentMarks;
       String grade;
       if(total >= 90){
        grade = "A+";
       }
       else if(total >= 80){
        grade = "A";
        }
       else if(total >= 70){
        grade = "B";
       }
       else if(total >= 60){
        grade = "C";
        }
       else{
         grade = "F";
       }
       model.addRow(new Object[]{
        idField.getText(),
        nameField.getText(),
        courseBox.getSelectedItem(),
        marks1,
        marks2,
        marks3,
        assignmentMarks,
        codeField.getText(),
       creditField.getText(),
        total,
        grade
       });

      saveData();
      clearFields();
       });
      updateBtn.addActionListener(e -> {
      int row = table.getSelectedRow();
      if(row >= 0){
        int assignment = Integer.parseInt(AssignmentField.getText());
        int quiz = Integer.parseInt(QuizField.getText());
        int mid = Integer.parseInt(MidtermField.getText());
        int finalExam = Integer.parseInt(FinalExamField.getText());
        int total = assignment + quiz + mid + finalExam;
        String grade;
        if(total >= 90){
            grade = "A+";
        }
        else if(total >= 80){
            grade = "A";
        }
        else if(total >= 70){
            grade = "B";
        }
        else if(total >= 60){
            grade = "C";
        }
        else{
            grade = "F";
        }
        model.setValueAt(idField.getText(), row, 0);
        model.setValueAt(nameField.getText(), row, 1);
        model.setValueAt(courseBox.getSelectedItem(), row, 2);
        model.setValueAt(assignment, row, 3);
        model.setValueAt(quiz, row, 4);
        model.setValueAt(mid, row, 5);
        model.setValueAt(finalExam, row, 6);
        model.setValueAt(codeField.getText(), row, 7);
        model.setValueAt(creditField.getText(), row, 8);
        model.setValueAt(total, row, 9);
        model.setValueAt(grade, row, 10);
        saveData();
        clearFields();
        }
        else{
        JOptionPane.showMessageDialog(null,"Please Select a Record");
        }
        });
       deleteBtn.addActionListener(e -> {
        int row = table.getSelectedRow();
        if(row >= 0){
        model.removeRow(row);
        saveData();
        clearFields();
        }
        else{
        JOptionPane.showMessageDialog(null,"Please Select a Record");
        }
        });
        loadData();
        setVisible(true);
    }
    public void clearFields(){
    idField.setText("");
    nameField.setText("");
    AssignmentField.setText("");
    QuizField.setText("");
    MidtermField.setText("");
    FinalExamField.setText("");
    codeField.setText("");
    creditField.setText("");
}
public void saveData(){
    try{
        FileWriter fw = new FileWriter(fileName);
        for(int i=0; i<model.getRowCount(); i++){
            for(int j=0; j<model.getColumnCount(); j++){
                fw.write(model.getValueAt(i,j).toString());
                if(j < model.getColumnCount()-1){
                    fw.write(",");  }
            }
            fw.write("\n");
        }
        fw.close();
    }
    catch(Exception e){
        JOptionPane.showMessageDialog(null,"Data Save Error"); }
}
public void loadData(){
    try{
        File file = new File(fileName);
        if(!file.exists()){
            return;
        }
        Scanner sc = new Scanner(file);
        while(sc.hasNextLine()){
            String data[] = sc.nextLine().split(",");
            model.addRow(data); }
        sc.close();
    }
    catch(Exception e){
        JOptionPane.showMessageDialog(null,"Data Load Error");  }
}
    public static void main(String[] args){
        new CourseManagement();
    }
}