class MySQLDatabase{ // Low level module
    public void saveToSQL(String data){
        System.out.println("Data saved to MySQL");
    }
}

class MongoDBDatabase{ // Low level module
    public void saveToMongo(String data){
        System.out.println("Data saved to MongoDB");
    }
}

class UserService{ // High level module - Tightly coupled
    private final MySQLDatabase sqlDB = new MySQLDatabase();
    private final MongoDBDatabase mongoDB = new MongoDBDatabase();

    public void storeUserToSQL(String user){
        sqlDB.saveToSQL(user);
    }

    public void storeUserToMongo(String user){
        mongoDB.saveToMongo(user);
    }
}

public class DIP_Violated {
    public static void main(String[] args){
        UserService userService = new UserService();
        userService.storeUserToSQL("Hayat");
        userService.storeUserToMongo("Hayat");
    }
}
