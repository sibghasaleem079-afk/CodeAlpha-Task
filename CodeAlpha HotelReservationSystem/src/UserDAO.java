package src;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
public class UserDAO {
    MongoDatabase db;
    public UserDAO() {
        db = MongoDBConnection.getDatabase();
    }
    public void createUser(String username, String password) {
        MongoCollection<Document> collection =
                db.getCollection("Users");
        Document user = new Document("username", username)
                .append("password", password);
        collection.insertOne(user);
        System.out.println("User Added Successfully");
    }
    public boolean login(String username, String password) {
        MongoCollection<Document> collection =
                db.getCollection("Users");
        Document user = collection.find(
                new Document("username", username)
                .append("password", password)
        ).first();
        return user != null;
    }
}