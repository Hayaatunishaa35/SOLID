
class Data{
    public int value;

    public Data(int value){
        this.value = value;
    }
}


class SaveToDB{
    Data data;
    
    public SaveToDB(Data data){
        this.data = data;
    }

    public void saveToSQLDB(){
        System.out.println(data.value + " - Data is save to SQL DB");
    }

    public void saveToMongoDB(){
        System.out.println(data.value + " - Data is save to Mongo DB");
    }

    public void saveToFile(){
        System.out.println(data.value + " - Data is save to File");
    }
}

public class OCPViolated {
    public static void main(String[] args){
        SaveToDB object = new SaveToDB(new Data(3));

        object.saveToFile();
        object.saveToMongoDB();
        object.saveToSQLDB();
    }
}
