package src;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
public class MongoDBConnection {
    private static final String URL = 
         "mongodb://localhost:27017";
    private static MongoClient mongoClient;
    public static MongoDatabase getDatabase(){
        if(mongoClient == null){
         mongoClient = MongoClients.create(URL);
         System.out.println("MongoDB Connected Successfully");
        }
        return mongoClient.getDatabase("HotelReservation");
    }
}