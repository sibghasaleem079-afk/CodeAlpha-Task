import com.mongodb.client.MongoCollection;

import java.util.ArrayList;

import org.bson.Document;


public class PortfolioDAO {


    private MongoCollection<Document> collection;


    public PortfolioDAO(){


        collection =
                MongoDBConnection
                .getDatabase()
                .getCollection("Portfolio");


    }


public ArrayList<Document> getPortfolioStocks(){


    ArrayList<Document> stocks = new ArrayList<>();


    for(Document doc : collection.find()){


        stocks.add(doc);


    }


    return stocks;

}

    public void addPortfolioStock(
            String symbol,
            String company,
            double price,
            int quantity
    ){


        Document doc = new Document();


        doc.append("symbol", symbol);

        doc.append("company", company);

        doc.append("price", price);

        doc.append("quantity", quantity);



        collection.insertOne(doc);


    }
    public double getPortfolioValue() {

    double total = 0;

    for (Document stock : collection.find()) {

        total += stock.getDouble("price") *
                 stock.getInteger("quantity");

    }

    return total;
}


}