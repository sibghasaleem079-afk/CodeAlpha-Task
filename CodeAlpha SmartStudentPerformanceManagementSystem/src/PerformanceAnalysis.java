import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.Scanner;
public class PerformanceAnalysis extends JFrame {
    JTextField searchField;
    JLabel idLabel;
    JLabel nameLabel;
    JLabel departmentLabel;
    JLabel semesterLabel;
    JLabel totalLabel;
    JLabel percentageLabel;
    JLabel gradeLabel;
    JTable table;
    JLabel highestLabel;
    JLabel lowestLabel;
    JLabel averageLabel;
    DefaultTableModel model;
    String profileFile = "studentProfile.txt";
    String courseFile = "courseManagement.txt";
    PerformanceAnalysis(){
    setTitle("Performance Analysis");
    setSize(900,650);
    setLocationRelativeTo(null);
    setLayout(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    JLabel title = new JLabel(
                "Student Performance Report",
                SwingConstants.CENTER
        );
    title.setBounds(200,20,500,40);
    title.setFont(
                new Font("Arial",Font.BOLD,25) );
    title.setForeground(
                new Color(0,100,50) );
    add(title);
    JLabel search = new JLabel("Student ID:");
    search.setBounds(40,90,100,25);
        add(search);
        searchField = new JTextField();
        searchField.setBounds(150,90,180,25);
        add(searchField);
        JButton searchBtn = new JButton("Generate Report");
        searchBtn.setBounds(350,90,150,30);
        add(searchBtn);
        idLabel = new JLabel("Student ID:");
        idLabel.setBounds(40,150,250,25);
        add(idLabel);
        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(40,180,250,25);
        add(nameLabel);
        departmentLabel = new JLabel("Department:");
        departmentLabel.setBounds(350,150,250,25);
        add(departmentLabel);
        semesterLabel = new JLabel("Semester:");
        semesterLabel.setBounds(350,180,250,25);
        add(semesterLabel);
        model = new DefaultTableModel();
        model.addColumn("Course");
        model.addColumn("Code");
        model.addColumn("Credit");
        model.addColumn("Marks");
        model.addColumn("Grade");
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(40,250,800,200);
        add(sp);
        totalLabel = new JLabel("Total Marks:");
        totalLabel.setBounds(40,480,200,25);
        add(totalLabel);
        percentageLabel = new JLabel("Percentage:");
        percentageLabel.setBounds(300,480,200,25);
        add(percentageLabel);
        gradeLabel = new JLabel("Overall Grade:");
        gradeLabel.setBounds(600,480,200,25);
        add(gradeLabel);
        highestLabel = new JLabel("Highest Score:");
        highestLabel.setBounds(40,520,250,25);
        add(highestLabel);
        lowestLabel = new JLabel("Lowest Score:");
        lowestLabel.setBounds(300,520,250,25);
        add(lowestLabel);
        averageLabel = new JLabel("Average Score:");
        averageLabel.setBounds(600,520,250,25);
        add(averageLabel);
        searchBtn.addActionListener(e -> {
            generateReport(
                    searchField.getText()  );
        });
        setVisible(true);
    }
    public void generateReport(String studentID){
        model.setRowCount(0);
        boolean found = false;
        String name="";
        String department="";
        String semester="";
        try{
            File file = new File(profileFile);
            Scanner sc = new Scanner(file);
            while(sc.hasNextLine()){
                String data[] = sc.nextLine().split(",");
                if(data[0].equalsIgnoreCase(studentID)){
                    found=true;
                    name=data[1];
                    department=data[2];
                    semester=data[3];
                    break;
                }
            }
            sc.close();
            if(!found){
                JOptionPane.showMessageDialog(
                        null,
                        "Student Not Found"
                );
                return;
            }
            idLabel.setText(
                    "Student ID: "+studentID
            );
            nameLabel.setText(
                    "Name: "+name
            );
            departmentLabel.setText(
                    "Department: "+department
            );
            semesterLabel.setText(
                    "Semester: "+semester
            );
            int totalMarks=0;
            int subjects=0;
            int highest = 0;
            int lowest = 999;
            String highestCourse="";
            String lowestCourse="";
            Scanner courseScanner =
                    new Scanner(new File(courseFile));
            while(courseScanner.hasNextLine()){
                String data[] =
                        courseScanner.nextLine().split(",");
                if(data[0].equalsIgnoreCase(studentID)){
                    model.addRow(new Object[]{
                            data[2],
                            data[7],
                            data[8],
                            data[9],
                            data[10]
                    });
                    int marks = Integer.parseInt(data[9]);
                totalMarks += marks;
                subjects++;
                if(marks > highest){
                highest = marks;
                highestCourse = data[2];}
                if(marks < lowest){
               lowest = marks;
                lowestCourse = data[2];}}
            }
            courseScanner.close();
            if(subjects>0){
                double percentage =
                        (double)totalMarks / subjects;
                totalLabel.setText(
                        "Total Marks: "+totalMarks
                );
                percentageLabel.setText(
                        "Percentage: "+percentage+"%"
                );
                String grade;
                if(percentage>=90)
                    grade="A+";
                else if(percentage>=80)
                    grade="A";
                else if(percentage>=70)
                    grade="B";
                else if(percentage>=60)
                    grade="C";
                else
                    grade="F";
                gradeLabel.setText(
                        "Overall Grade: "+grade
                ); 
                highestLabel.setText(
               "Highest: "+highestCourse+" ("+highest+")");
                lowestLabel.setText(
               "Lowest: "+lowestCourse+" ("+lowest+")"
                );
averageLabel.setText(
    String.format("Average: %.2f%%", percentage)
); }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(
                    null,
                    "Error Loading Data"
            );  }
    }
    public static void main(String args[]){
        new PerformanceAnalysis();
    }
}