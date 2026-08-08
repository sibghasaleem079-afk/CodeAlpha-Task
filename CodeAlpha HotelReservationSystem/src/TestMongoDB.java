package src;
import com.mongodb.client.MongoDatabase;
public class TestMongoDB {
    public static void main(String[] args) {
        MongoDatabase db = MongoDBConnection.getDatabase();
        System.out.println("Database Name: " + db.getName());
    }
}