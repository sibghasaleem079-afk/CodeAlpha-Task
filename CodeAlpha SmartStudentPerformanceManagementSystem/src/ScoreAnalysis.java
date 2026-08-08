import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
public class ScoreAnalysis extends JFrame {
    JTextArea resultArea;
    String profileFile = "studentProfile.txt";
    String courseFile = "courseManagement.txt";
    ScoreAnalysis(){
        setTitle("Score Analysis");
        setSize(700,500);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JLabel title = new JLabel(
                "Student Score Analysis",
                SwingConstants.CENTER
        );
        title.setBounds(150,20,400,40);
        title.setFont(
                new Font("Arial",Font.BOLD,25)
        );
        title.setForeground(
                new Color(0,100,50)
        );
        add(title);
        JButton calculateBtn = new JButton("Calculate");
        calculateBtn.setBounds(280,90,120,35);
        add(calculateBtn);
        resultArea = new JTextArea();
        resultArea.setFont(
                new Font("Arial",Font.PLAIN,16)
        );
        JScrollPane sp = new JScrollPane(resultArea);
        sp.setBounds(80,160,520,220);
        add(sp);
        calculateBtn.addActionListener(e -> {
            calculateScore();
  });
        setVisible(true);
    }
    public void calculateScore(){
        ArrayList<String> ids = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();
        try{
            Scanner sc = new Scanner(new File(profileFile));
            while(sc.hasNextLine()){
                String data[] = sc.nextLine().split(",");
                ids.add(data[0]);
                names.add(data[1]);
                marks.add(0);
            }
            sc.close();
            Scanner courseScanner =
                    new Scanner(new File(courseFile));
            while(courseScanner.hasNextLine()){
                String data[] =
                        courseScanner.nextLine().split(",");
                String id = data[0];
                int total =
                        Integer.parseInt(data[9]);
                for(int i=0;i<ids.size();i++){
                    if(ids.get(i).equalsIgnoreCase(id)){
                        marks.set(
                                i,
                                marks.get(i)+total
                        );}}
            }
            courseScanner.close();
            int highestIndex = 0;
            int lowestIndex = 0;
            for(int i=1;i<marks.size();i++){
                if(marks.get(i) >
                        marks.get(highestIndex)){
                    highestIndex=i;  }
                if(marks.get(i) <
                        marks.get(lowestIndex)){
                    lowestIndex=i;  }
            }
            double centerMarks =
                    (marks.get(highestIndex)
                    +
                    marks.get(lowestIndex))
                    /2.0;
            int averageIndex = 0;
            double difference =
                    Math.abs(
                    marks.get(0)-centerMarks
                    );
            for(int i=1;i<marks.size();i++){
                double current =
                        Math.abs(
                        marks.get(i)-centerMarks
                        );
                if(current < difference){
                    difference=current;
                    averageIndex=i;  }
            }
            resultArea.setText(
                    "Highest Scoring Student\n\n"+
                    "Name: "+names.get(highestIndex)+
                    "\nID: "+ids.get(highestIndex)+
                    "\nMarks: "+marks.get(highestIndex)+
                    "\n\n----------------------\n\n"+
                    "Average Scoring Student\n\n"+
                    "Name: "+names.get(averageIndex)+
                    "\nID: "+ids.get(averageIndex)+
                    "\nMarks: "+marks.get(averageIndex)+
                    "\n\n----------------------\n\n"+
                    "Lowest Scoring Student\n\n"+
                    "Name: "+names.get(lowestIndex)+
                    "\nID: "+ids.get(lowestIndex)+
                    "\nMarks: "+marks.get(lowestIndex)
            );
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(
                    null,
                    "Error Loading Data"
            );
        }
    }
    public static void main(String args[]){
        new ScoreAnalysis();
    }
}