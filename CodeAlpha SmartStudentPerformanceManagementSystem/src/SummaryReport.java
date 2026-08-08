import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;
public class SummaryReport extends JFrame {
    JTable table;
    DefaultTableModel model;
    String profileFile = "studentProfile.txt";
    String courseFile = "courseManagement.txt";
    SummaryReport(){
        setTitle("Student Summary Report");
        setSize(900,600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JLabel title = new JLabel(
                "Overall Student Summary Report",
                SwingConstants.CENTER
        );
        title.setBounds(200,20,500,40);
        title.setFont(
            new Font("Arial",Font.BOLD,25)
        );
        title.setForeground(
             new Color(0,100,50)
        );
        add(title);
        model = new DefaultTableModel();
        model.addColumn("Student ID");
        model.addColumn("Name");
        model.addColumn("Department");
        model.addColumn("Semester");
        model.addColumn("Total Marks");
        model.addColumn("Grade");
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(40,120,800,300);
        add(sp);
        JButton generateBtn =
        new JButton("Generate Report");
        generateBtn.setBounds(
             350,70,180,35
        );
        add(generateBtn);
        generateBtn.addActionListener(e -> {
        generateReport();
        });
        setVisible(true);
    }
    public void generateReport(){
        model.setRowCount(0);
        ArrayList<String> ids = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> departments = new ArrayList<>();
        ArrayList<String> semesters = new ArrayList<>();
        ArrayList<Integer> totals = new ArrayList<>();
        try{
            Scanner profileScanner =
                new Scanner(new File(profileFile));
            while(profileScanner.hasNextLine()){
                String data[] =
                profileScanner.nextLine().split(",");
                ids.add(data[0]);
                names.add(data[1]);
                departments.add(data[2]);
                semesters.add(data[3]);
                totals.add(0);
            }
            profileScanner.close();
            Scanner courseScanner =
                new Scanner(new File(courseFile));
            while(courseScanner.hasNextLine()){
                String data[] =
                     courseScanner.nextLine().split(",");
                String id = data[0];
                int marks =
                     Integer.parseInt(data[9]);
                for(int i=0;i<ids.size();i++){
                    if(ids.get(i).equalsIgnoreCase(id)){
                    totals.set(
                            i,
                            totals.get(i)+marks
                        );
                    } }
            }
            courseScanner.close();
            for(int i=0;i<ids.size();i++){
                String grade;
                int total = totals.get(i);
                if(total >= 400){
                    grade="A+";
                }
                else if(total >=300){
                    grade="A";
                }
                else if(total >=200){
                    grade="B";
                }
                else if(total >=100){
                    grade="C";
                }
                else{
                    grade="F";
                }
                model.addRow(new Object[]{
                        ids.get(i),
                        names.get(i),
                        departments.get(i),
                        semesters.get(i),
                        total,
                        grade
                }); }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(
                    null,
                    "Error Loading Report"
            ); }
    }
    public static void main(String args[]){
        new SummaryReport(); }
}