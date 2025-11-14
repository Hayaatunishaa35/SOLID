
// Single interface for all shapes
interface Shape{
    double area();
    double volume();
}

// Square is a 2D shape but is forced to implement volume() -> ISP Violated
class Square implements Shape{
    private double side;

    public Square(double side){
        this.side = side;
    }

    @Override
    public double area(){
        return side*side;
    }

    @Override
    public double volume(){
        throw new UnsupportedOperationException("The shape is 2D, volume cannot be determined");
    }
}

class Cube implements Shape{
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

public class ISP_Violated {
    public static void main(String[] args){
        Square square = new Square(5);
        Cube cube = new Cube(3);

        System.out.println(square.area() + " " + square.volume());
        System.out.println(cube.area() + " " + cube.volume());
    }
}