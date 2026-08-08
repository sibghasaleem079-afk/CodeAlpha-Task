import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.Date;

public class TransactionDAO {

    MongoCollection<Document> collection;
    MongoDatabase db;

    public TransactionDAO() {

        db = MongoDBConnection.getDatabase();

        collection = db.getCollection("Transactions");
    }

    public ArrayList<Document> getTransactions() {

        ArrayList<Document> list = new ArrayList<>();

        for (Document doc : collection.find()) {

            list.add(doc);

        }

        return list;
    }

    public void addTransaction(String symbol, int quantity, String type) {

        Document transaction = new Document();

        transaction.append("symbol", symbol);
        transaction.append("quantity", quantity);
        transaction.append("type", type);
        transaction.append("date", new Date());

        collection.insertOne(transaction);
    }
}