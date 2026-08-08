import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;


public class MongoDBConnection {


    private static final String URL =
            "mongodb://localhost:27017";


    private static MongoClient client;


    private static MongoDatabase database;



    public static MongoDatabase getDatabase(){


        if(database == null){


            client = MongoClients.create(URL);


            database = client.getDatabase(
                    "StockTradingDB"
            );


            System.out.println(
                    "MongoDB Connected Successfully"
            );

        }


        return database;


    }


}