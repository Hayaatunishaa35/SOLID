// Clients should not be forced to depend on interfaces they do not use
// Its better to have many small client specific interfaces than one large, general purpose interface 

// Separate interface for different usecases
interface twoDShape{
    double area();
}

interface threeDShape{
    double area();
    double volume();    
}

class Square implements twoDShape{
    private double side;

    public Square(double side){
        this.side = side;
    }

    @Override
    public double area(){
        return side*side;
    }
}

class Cube implements threeDShape{
    private double side;

    public Cube(double side){
        this.side = side;
    }

    @Override
    public double area(){
        return 6*side*side;
    }

    @Override
    public double volume(){
        return side*side*side;
    }
}

public class ISP_Followed {
    public static void main(String[] args){
        Square square = new Square(5);
        Cube cube = new Cube(3);

        System.out.println(square.area());
        System.out.println(cube.area() + " " + cube.volume());
    }
}