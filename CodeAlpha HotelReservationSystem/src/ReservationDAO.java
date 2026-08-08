package src;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import com.mongodb.client.FindIterable;
public class ReservationDAO {
    MongoDatabase db;
    public ReservationDAO(){
        db = MongoDBConnection.getDatabase();
    }
     public String getRoomNoByBookingId(String bookingId){
    MongoCollection<Document> collection =
            db.getCollection("Reservations");
    Document doc = collection.find(
            new Document("bookingId", bookingId)
    ).first();
    if(doc != null){
        return doc.getString("roomNo");
    }
    return null;
}
    public void addReservation(String bookingId,
                         String customerId,
                         String roomNo,
                        String checkIn,
                         String checkOut,
                        String status){
        MongoCollection<Document> collection =
                db.getCollection("Reservations");
        Document reservation = new Document("bookingId", bookingId)
                .append("customerId", customerId)
                .append("roomNo", roomNo)
                .append("checkIn", checkIn)
                .append("checkOut", checkOut)
                .append("status", status);
        collection.insertOne(reservation);
        System.out.println("Reservation Saved in MongoDB");
    }
    public boolean bookingExists(String bookingId){
    MongoCollection<Document> collection =
            db.getCollection("Reservations");
    Document doc = collection.find(
            new Document("bookingId", bookingId)
    ).first();
    return doc != null;
}
    public boolean cancelReservation(String bookingId){
    MongoCollection<Document> collection =
            db.getCollection("Reservations");
    var result = collection.updateOne(
            new Document("bookingId", bookingId),
            new Document("$set",
            new Document("status","Cancelled"))
    );
    return result.getModifiedCount() > 0;
}
    public ArrayList<Document> getAllReservations(){
    ArrayList<Document> list = new ArrayList<>();
    MongoCollection<Document> collection =
            db.getCollection("Reservations");
    FindIterable<Document> documents =
            collection.find();
    for(Document doc : documents){
        list.add(doc);
    }
    return list;
}
}