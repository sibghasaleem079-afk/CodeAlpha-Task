public class Transaction {

    private String stockSymbol;
    private String type;
    private int quantity;
    private double price;

    public Transaction(String stockSymbol, String type, int quantity, double price) {

        this.stockSymbol = stockSymbol;
        this.type = type;
        this.quantity = quantity;
        this.price = price;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public String getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}
