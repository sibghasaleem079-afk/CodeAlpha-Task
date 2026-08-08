package src;
import com.mongodb.client.MongoDatabase;
public class DashboardDAO {
    MongoDatabase db;
    public DashboardDAO(){
        db = MongoDBConnection.getDatabase();
    }
    public long getTotalCustomers(){
        return db.getCollection("Customers")
            .countDocuments();
    }
    public long getTotalRooms(){
        return db.getCollection("Rooms")
            .countDocuments();
    }
    public long getTotalBookings(){
        return db.getCollection("Reservations")
            .countDocuments();

    }
    public double getTotalRevenue(){
        double total = 0;
        for(org.bson.Document doc :
                db.getCollection("Payments").find()){
            try{
                total += Double.parseDouble(
                doc.getString("amount")
                );
            }
            catch(Exception e){
             }
        }
        return total; }
}
