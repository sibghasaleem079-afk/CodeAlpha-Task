package src;
import com.mongodb.client.MongoDatabase;
public class DatabaseSetup {
    public static void main(String[] args) {
        MongoDatabase db = MongoDBConnection.getDatabase();
        db.createCollection("Users");
        db.createCollection("Rooms");
        db.createCollection("Reservations");
        System.out.println("Collections Created Successfully");

    }
}