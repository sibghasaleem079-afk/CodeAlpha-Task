import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import org.bson.Document;
import java.util.ArrayList;


public class PortfolioPanel extends JPanel {


    JTable table;
    DefaultTableModel model;


    public PortfolioPanel(){


        setLayout(null);

        setBackground(new Color(15,23,42));



        JLabel title = new JLabel("My Portfolio");

        title.setBounds(20,20,200,30);

        title.setFont(new Font("Arial",Font.BOLD,22));

        title.setForeground(Color.WHITE);

        add(title);


String[] columns = {

        "Symbol",
        "Company",
        "Price",
        "Quantity",
        "Total Value"

};



        model = new DefaultTableModel(columns,0);


        table = new JTable(model);


        table.setRowHeight(30);



        JScrollPane scrollPane = new JScrollPane(table);


        scrollPane.setBounds(20,70,600,250);


        add(scrollPane);



        loadStocks();


    }





 public void loadStocks(){


    PortfolioDAO dao = new PortfolioDAO();


    ArrayList<Document> stocks =
            dao.getPortfolioStocks();



    for(Document stock : stocks){


        model.addRow(new Object[]{


                stock.getString("symbol"),

                stock.getString("company"),

                stock.getDouble("price"),

                stock.getInteger("quantity"),

                stock.getDouble("price") *
                stock.getInteger("quantity")


        });


    }


}


}
