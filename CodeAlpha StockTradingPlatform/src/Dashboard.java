import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import javax.swing.table.DefaultTableModel;


public class Dashboard extends JFrame {


    public Dashboard(){


        setTitle("Stock Trading Platform - Dashboard");

        setSize(1000,650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        // ================= MAIN PANEL =================


        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(null);

        mainPanel.setBackground(new Color(15,23,42));



        // ================= LOGO =================


        ImageIcon logoIcon = new ImageIcon("Images/logo.png");

        Image logoImg = logoIcon.getImage()
                .getScaledInstance(60,60,Image.SCALE_SMOOTH);


        JLabel logo = new JLabel(new ImageIcon(logoImg));

        logo.setBounds(25,15,60,60);

        mainPanel.add(logo);



        // ================= TITLE =================


        JLabel title = new JLabel("STOCK TRADING PLATFORM");

        title.setBounds(100,20,500,40);

        title.setFont(new Font("Arial",Font.BOLD,28));

        title.setForeground(Color.WHITE);

        mainPanel.add(title);



        // ================= PROFILE =================


        ImageIcon userIcon = new ImageIcon("Images/profile.png");


        Image userImg = userIcon.getImage()
                .getScaledInstance(35,35,Image.SCALE_SMOOTH);


        JLabel profile = new JLabel(new ImageIcon(userImg));

        profile.setBounds(900,20,35,35);

        mainPanel.add(profile);



        JLabel welcome = new JLabel("Welcome, Trader");

        welcome.setBounds(760,22,130,30);

        welcome.setForeground(Color.WHITE);

        welcome.setFont(new Font("Arial",Font.BOLD,16));

        mainPanel.add(welcome);




        // ================= BALANCE CARD =================


        JPanel balanceCard = new JPanel();

        balanceCard.setBounds(40,100,250,130);

        balanceCard.setBackground(new Color(34,197,94));

        balanceCard.setLayout(null);



        JLabel balanceTitle = new JLabel("Available Balance");

        balanceTitle.setBounds(20,20,200,30);

        balanceTitle.setForeground(Color.WHITE);

        balanceCard.add(balanceTitle);



        Account account = AccountManager.getAccount();

        JLabel balance = new JLabel(
        "$" + account.getBalance()
         );

        balance.setBounds(20,60,200,40);

        balance.setFont(new Font("Arial",Font.BOLD,28));

        balance.setForeground(Color.WHITE);

        balanceCard.add(balance);



        mainPanel.add(balanceCard);




        // ================= PORTFOLIO CARD =================


        JPanel portfolioCard = new JPanel();

        portfolioCard.setBounds(330,100,250,130);

        portfolioCard.setBackground(new Color(30,41,59));

        portfolioCard.setLayout(null);



        JLabel portfolioTitle = new JLabel("Portfolio Value");

        portfolioTitle.setBounds(20,20,200,30);

        portfolioTitle.setForeground(Color.WHITE);

        portfolioCard.add(portfolioTitle);


PortfolioDAO dao = new PortfolioDAO();

JLabel portfolioValue = new JLabel(
        "$" + dao.getPortfolioValue()
);

        portfolioValue.setBounds(20,55,200,40);

        portfolioValue.setFont(new Font("Arial",Font.BOLD,28));

        portfolioValue.setForeground(new Color(34,197,94));

        portfolioCard.add(portfolioValue);



        JButton portfolioBtn = new JButton("View Portfolio");

        portfolioBtn.setBounds(20,95,150,25);

        portfolioCard.add(portfolioBtn);



        portfolioBtn.addActionListener(e -> {


            JFrame frame = new JFrame("My Portfolio");


            PortfolioPanel portfolioPanel = new PortfolioPanel();


            frame.add(portfolioPanel);


            frame.setSize(700,450);


            frame.setLocationRelativeTo(null);


            frame.setVisible(true);


        });



        mainPanel.add(portfolioCard);





        // ================= MARKET TABLE =================


        String[] columns = {

                "Symbol",
                "Company",
                "Price",
                "Change",
                "Status"

        };


ArrayList<Stock> marketStocks = MarketData.getStocks();


Object[][] data = new Object[marketStocks.size()][5];


for(int i=0;i<marketStocks.size();i++){


    Stock stock = marketStocks.get(i);


    data[i][0] = stock.getSymbol();

    data[i][1] = stock.getCompanyName();

    data[i][2] = "$" + stock.getPrice();

    data[i][3] = "+1.20%";

    data[i][4] = "▲ Bullish";


}



        DefaultTableModel model =
                new DefaultTableModel(data,columns);



        JTable table = new JTable(model);


        table.setRowHeight(30);


        table.setFont(new Font("Arial",Font.PLAIN,14));


        JScrollPane scrollPane =
                new JScrollPane(table);



        scrollPane.setBounds(40,260,900,230);


        mainPanel.add(scrollPane);





        // ================= BUY SELL PANEL =================


        BuySellPanel buySellPanel = new BuySellPanel();


        buySellPanel.setBounds(40,510,600,150);


        mainPanel.add(buySellPanel);
        JButton transactionBtn = new JButton("Transaction History");


transactionBtn.setBounds(700,530,200,40);


transactionBtn.setBackground(new Color(59,130,246));

transactionBtn.setForeground(Color.WHITE);


mainPanel.add(transactionBtn);



transactionBtn.addActionListener(e -> {


    JFrame frame = new JFrame("Transaction History");


    TransactionHistoryPanel historyPanel =
            new TransactionHistoryPanel();


    frame.add(historyPanel);


    frame.setSize(700,450);


    frame.setLocationRelativeTo(null);


    frame.setVisible(true);


});





        // ================= ADD MAIN PANEL =================


        add(mainPanel);


        setVisible(true);


    }


}