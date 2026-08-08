import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;


public class UserDAO {


    private MongoDatabase database;


    public UserDAO(){

        database = MongoDBConnection.getDatabase();

    }



    public void registerUser(User user){


        MongoCollection<Document> collection =
                database.getCollection("Users");



        Document document = new Document();

        document.append("fullName", user.getFullName());

        document.append("username", user.getUsername());

        document.append("email", user.getEmail());

        document.append("password", user.getPassword());

        document.append("balance", user.getBalance());



        collection.insertOne(document);


    }

}