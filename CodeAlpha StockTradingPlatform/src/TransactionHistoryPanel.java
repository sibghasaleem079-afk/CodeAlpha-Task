import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import org.bson.Document;


public class TransactionHistoryPanel extends JPanel {


    JTable table;
    DefaultTableModel model;


    public TransactionHistoryPanel(){


        setLayout(new BorderLayout());


        setBackground(new Color(15,23,42));


        String[] columns = {

                "Symbol",
                "Quantity",
                "Type"

        };


        model = new DefaultTableModel(columns,0);


        table = new JTable(model);


        table.setRowHeight(30);


        JScrollPane scrollPane =
                new JScrollPane(table);


        add(scrollPane, BorderLayout.CENTER);



        loadTransactions();


    }



    public void loadTransactions(){


        TransactionDAO dao =
                new TransactionDAO();


        ArrayList<Document> transactions =
                dao.getTransactions();



        for(Document doc : transactions){


            model.addRow(new Object[]{


                    doc.getString("symbol"),

                    doc.getInteger("quantity"),

                    doc.getString("type")


            });


        }


    }


}