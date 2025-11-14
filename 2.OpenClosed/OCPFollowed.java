
class Data{
    public int value;

    public Data(int value){
        this.value = value;
    }
}

interface DBPersistence {
    public void save();
}

class SaveToSQLDB implements DBPersistence{
    Data data;
    
    public SaveToSQLDB(Data data){
        this.data = data;
    }

    public void save(){
        System.out.println(data.value + " - Data is saved to SQL DB");
    }
}


class saveToMongoDB implements DBPersistence{
    Data data;
    
    public saveToMongoDB(Data data){
        this.data = data;
    }

    public void save(){
        System.out.println(data.value + " - Data is saved to Mongo DB");
    }
}


class saveToFile implements DBPersistence{
    Data data;
    
    public saveToFile(Data data){
        this.data = data;
    }

    public void save(){
        System.out.println(data.value + " - Data is saved to File");
    }
}


public class OCPFollowed {
    public static void main(String[] args){
        SaveToSQLDB object1 = new SaveToSQLDB(new Data(3));
        saveToMongoDB object2 = new saveToMongoDB(new Data(4));
        saveToFile object3 = new saveToFile(new Data(5));

        object1.save();
        object2.save();
        object3.save();
    }
}
