import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class LoginDAO {

    private MongoDatabase database;

    public LoginDAO() {
        database = MongoDBConnection.getDatabase();
    }

    public boolean checkLogin(String username, String password) {

        MongoCollection<Document> collection =
                database.getCollection("Users");

        Document query = new Document();

        query.append("username", username);
        query.append("password", password);

        Document result = collection.find(query).first();

        if (result != null) {
            return true;
        }

        return false;
    }
}