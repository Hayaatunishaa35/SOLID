// DIP - High level module should not depend on low level module, both should depend on abstraction
// Abstraction should not depend on details, details should depend on abstraction

// Abstraction (Interface)
interface Database{
    void save(String data);
}

// Low level module depending on abstraction
class MySQLDatabase implements Database{
    @Override
    public void save(String data){
        System.out.println("Data saved to MySQL");
    }
}

class MongoDBDatabase implements Database{ // Low level module
    @Override
    public void save(String data){
        System.out.println("Data saved to MongoDB");
    }
}

class UserService{ // High level module depending on abstraction
    private final Database db;

    public UserService(Database db){
        this.db = db;
    }

    public void saveUser(String user){
        db.save(user);
    }
}

public class DIP_Followed {
    public static void main(String[] args){
        MySQLDatabase mySQLDatabase = new MySQLDatabase();
        MongoDBDatabase mongoDBDatabase = new MongoDBDatabase();
        
        UserService userService = new UserService(mySQLDatabase);
        userService.saveUser("Hayat");

        UserService userService2 = new UserService(mongoDBDatabase);
        userService2.saveUser("Hayat");
    }
}

