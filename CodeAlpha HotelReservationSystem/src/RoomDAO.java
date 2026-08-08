package src;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import com.mongodb.client.FindIterable;
public class RoomDAO {
    MongoDatabase db;
    public RoomDAO(){
        db = MongoDBConnection.getDatabase();
    }
    public void addRoom(String roomNo, String type, String price, String status){
        MongoCollection<Document> collection =
                db.getCollection("Rooms");
        Document room = new Document("roomNo", roomNo)
                .append("type", type)
                .append("price", price)
                .append("status", status);
        collection.insertOne(room);
        System.out.println("Room Saved in MongoDB"); }
    public boolean roomAvailable(String roomNo){
    MongoCollection<Document> collection =
            db.getCollection("Rooms");
    Document doc = collection.find(
            new Document("roomNo", roomNo)
            .append("status","Available")
    ).first();
    return doc != null;
}
    public void updateRoomStatus(String roomNo, String status){
    MongoCollection<Document> collection =
            db.getCollection("Rooms");
    collection.updateOne(
            new Document("roomNo", roomNo),
            new Document("$set",
            new Document("status", status)) );
}
    public ArrayList<Document> getAvailableRooms(){
    ArrayList<Document> list = new ArrayList<>();
    MongoCollection<Document> collection =
            db.getCollection("Rooms");
    FindIterable<Document> rooms =
            collection.find(
            new Document("status","Available")
            );
    for(Document room : rooms){
        list.add(room);
    }
    return list;}
}