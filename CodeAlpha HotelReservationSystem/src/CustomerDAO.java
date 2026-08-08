package src;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
public class CustomerDAO {
    MongoDatabase db;
    public CustomerDAO(){
        db = MongoDBConnection.getDatabase(); }
    public boolean customerExists(String customerid){
    MongoCollection<Document> collection =
        db.getCollection("Customers");
    Document doc = collection.find(
         new Document("customerid", customerid)
    ).first();
    return doc != null;
}
    public void addCustomer(String customerid, String name, String phone,
        String email, String address){
        MongoCollection<Document> collection =
         db.getCollection("Customers");
        Document customer = new Document("customerid", customerid)
                .append("name", name)
                .append("phone", phone)
                .append("email", email)
                .append("address", address);
        collection.insertOne(customer);
        System.out.println("Customer Saved in MongoDB");
    }
}