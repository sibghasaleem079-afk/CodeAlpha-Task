import javax.swing.*;
import java.awt.*;

public class BuySellPanel extends JPanel {

    TransactionDAO dao;
    PortfolioDAO portfolioDAO;
    Account account;
    Portfolio portfolio;

    JTextField symbolField;
    JTextField quantityField;

    JButton buyButton;
    JButton sellButton;

    public BuySellPanel() {

        portfolio = PortfolioManager.getPortfolio();

        portfolioDAO = new PortfolioDAO();
        dao = new TransactionDAO();

        account = AccountManager.getAccount();

        setLayout(null);
        setBackground(new Color(30, 41, 59));

        JLabel title = new JLabel("Buy / Sell Stocks");
        title.setBounds(20, 15, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        add(title);

        JLabel symbol = new JLabel("Stock Symbol");
        symbol.setBounds(20, 60, 120, 25);
        symbol.setForeground(Color.WHITE);
        add(symbol);

        symbolField = new JTextField();
        symbolField.setBounds(20, 85, 180, 35);
        add(symbolField);

        JLabel quantity = new JLabel("Quantity");
        quantity.setBounds(200, 60, 100, 25);
        quantity.setForeground(Color.WHITE);
        add(quantity);

        quantityField = new JTextField();
        quantityField.setBounds(230, 85, 120, 35);
        add(quantityField);

        buyButton = new JButton("Buy");
        buyButton.setBounds(380, 80, 100, 40);
        buyButton.setBackground(new Color(34, 197, 94));
        buyButton.setForeground(Color.WHITE);
        add(buyButton);

        sellButton = new JButton("Sell");
        sellButton.setBounds(500, 80, 100, 40);
        sellButton.setBackground(new Color(239, 68, 68));
        sellButton.setForeground(Color.WHITE);
        add(sellButton);


        // ================= BUY =================

        buyButton.addActionListener(e -> {

            String stockSymbol =
                    symbolField.getText().trim().toUpperCase();

            int stockQuantity;

            try {

                stockQuantity =
                        Integer.parseInt(quantityField.getText().trim());

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid quantity"
                );

                return;
            }

            if (stockSymbol.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter stock symbol"
                );

                return;
            }


            // Find stock from MarketData

            Stock selectedStock = null;

            for (Stock stock : MarketData.getStocks()) {

                if (stock.getSymbol().equalsIgnoreCase(stockSymbol)) {

                    selectedStock = stock;

                    break;
                }
            }


            // Invalid symbol

            if (selectedStock == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid stock symbol"
                );

                return;
            }


            // Get actual company and price

            String company =
                    selectedStock.getCompanyName();

            double stockPrice =
                    selectedStock.getPrice();


            // Calculate total amount

            double totalAmount =
                    stockPrice * stockQuantity;


            // Check balance

            boolean balanceCheck =
                    account.deductBalance(totalAmount);


            if (balanceCheck) {

                // Add to Portfolio

                portfolio.buyStock(
                        stockSymbol,
                        company,
                        stockPrice,
                        stockQuantity
                );


                // Save Transaction

                dao.addTransaction(
                        stockSymbol,
                        stockQuantity,
                        "BUY"
                );


                // Save Portfolio in MongoDB

                portfolioDAO.addPortfolioStock(
                        stockSymbol,
                        company,
                        stockPrice,
                        stockQuantity
                );


                JOptionPane.showMessageDialog(
                        this,
                        "Stock Bought Successfully\n"
                        + "Company: " + company
                        + "\nPrice: $" + stockPrice
                        + "\nQuantity: " + stockQuantity
                        + "\nTotal: $" + totalAmount
                );


            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Insufficient Balance"
                );
            }

        });


        // ================= SELL =================

        sellButton.addActionListener(e -> {

            String stockSymbol =
                    symbolField.getText().trim().toUpperCase();

            int stockQuantity;

            try {

                stockQuantity =
                        Integer.parseInt(quantityField.getText().trim());

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid quantity"
                );

                return;
            }


            // Find stock price from MarketData

            Stock selectedStock = null;

            for (Stock stock : MarketData.getStocks()) {

                if (stock.getSymbol().equalsIgnoreCase(stockSymbol)) {

                    selectedStock = stock;

                    break;
                }
            }


            if (selectedStock == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid stock symbol"
                );

                return;
            }


            double stockPrice =
                    selectedStock.getPrice();


            // Sell stock

            boolean sold =
                    portfolio.sellStock(
                            stockSymbol,
                            stockQuantity
                    );


            if (sold) {

                // Add correct amount according to stock price

                account.addBalance(
                        stockQuantity * stockPrice
                );


                // Save transaction

                dao.addTransaction(
                        stockSymbol,
                        stockQuantity,
                        "SELL"
                );


                JOptionPane.showMessageDialog(
                        this,
                        "Stock Sold Successfully\n"
                        + "Price: $" + stockPrice
                        + "\nQuantity: " + stockQuantity
                );


            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "You don't have enough stock"
                );
            }

        });

    }
}