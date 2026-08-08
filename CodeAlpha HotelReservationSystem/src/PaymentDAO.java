package src;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
    public class PaymentDAO {
    MongoDatabase db;
    public PaymentDAO(){
        db = MongoDBConnection.getDatabase();
    }
    public void addPayment(String paymentId, String bookingId, String customerId,String amount,
                    String method,String status){
        MongoCollection<Document> collection =
                db.getCollection("Payments");
        Document payment = new Document("paymentId", paymentId)
                .append("bookingId", bookingId)
                .append("customerId", customerId)
                .append("amount", amount)
                .append("method", method)
                .append("status", status);
        collection.insertOne(payment);
        System.out.println("Payment Saved in MongoDB");  }
}