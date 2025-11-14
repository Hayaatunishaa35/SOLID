// A condition which must be true after method runs, subclass must not make it weaker.

class Car{
    protected int speed;

    public Car(){
        speed=0;
    }

    public void accelerate(){
        System.out.println("Accelerating");
        speed+=20;
    }

    // PostCondition: Speed must reduce after brake
    public void brake(){
        System.out.println("Applying brakes");
        speed-=20;
    }
}

// Subclass copies or strenghten post condition to achieve LSP
class HybridCar extends Car{
    private int charge;

    public HybridCar(){
        super();
        charge = 0;
    }

    // Postcondition: Speed must reduse after break
    // Postcondition strengthning: Charge must increase

    @Override
    public void brake(){
        System.out.println("Applying brakes");
        speed-=20;
        charge+=10;
    }
}

public class PostCondition {
    public static void main(String[] args){
        Car myCar = new HybridCar();
        myCar.brake();
    }
}
