import java.util.ArrayList;

public class Portfolio {

    private ArrayList<Stock> stocks;

    public Portfolio() {
        stocks = new ArrayList<>();
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public ArrayList<Stock> getStocks() {
        return stocks;
    }

    public double getPortfolioValue() {

        double total = 0;

        for (Stock stock : stocks) {
            total += stock.getPrice() * stock.getQuantity();
        }

        return total;
    }

    public void buyStock(String symbol, String company, double price, int quantity) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {

                stock.setQuantity(
                    stock.getQuantity() + quantity
                );

                return;
            }
        }

        // New stock add
        stocks.add(
            new Stock(symbol, company, price, quantity)
        );
    }

    public boolean sellStock(String symbol, int quantity) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {

                if (stock.getQuantity() >= quantity) {

                    stock.setQuantity(
                        stock.getQuantity() - quantity
                    );

                    return true;
                }

                return false;
            }
        }

        return false;
    }
}