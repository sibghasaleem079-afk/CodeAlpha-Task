import java.util.ArrayList;


public class MarketData {


    public static ArrayList<Stock> getStocks(){


        ArrayList<Stock> stocks = new ArrayList<>();


        stocks.add(
                new Stock(
                        "AAPL",
                        "Apple",
                        195.20,
                        0
                )
        );


        stocks.add(
                new Stock(
                        "TSLA",
                        "Tesla",
                        248.80,
                        0
                )
        );


        stocks.add(
                new Stock(
                        "GOOGL",
                        "Google",
                        176.40,
                        0
                )
        );


        stocks.add(
                new Stock(
                        "MSFT",
                        "Microsoft",
                        430.15,
                        0
                )
        );


        stocks.add(
                new Stock(
                        "AMZN",
                        "Amazon",
                        182.70,
                        0
                )
        );


        return stocks;


    }


}
