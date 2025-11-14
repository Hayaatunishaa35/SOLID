
import java.util.*;

class Product{
    public String name;
    public int price;

    public Product(String name, int price){
        this.name = name;
        this.price = price;
    }
}

// Violating SRP: ShoppingCart is handling multiple responsibilities
class ShoppingCart{
    public ArrayList<Product> products;

    public ShoppingCart(){
        products = new ArrayList<>();
    }

    public void addProducts(Product p){
        products.add(p);
    }

    public ArrayList<Product> getProducts(){
        return products;
    }


    // 1. Calculates total price in cart.
    public int calculateTotalPrice(){
        int totalPrice = 0;
        
        for(Product p:products){
            totalPrice += p.price;
        }

        return totalPrice;
    }

    // 2. Violating SRP - Prints invoice (Should be in a separate class)
    public void generateInvoice(){
        System.out.println("Invoice");
        System.out.println("Products    Price");
        for(Product p: products){
            System.out.println(p.name+ "   "+p.price);
        }
        System.out.println("Total: " + calculateTotalPrice());
    }

    // 3. Violating SRP - Saves to DB (Should be in a separate class) 
    public void saveToDB(){
        System.out.println("Data saved in DB");
    }
}

public class SRPViolated {
    public static void main(String[] args){
        ShoppingCart cart = new ShoppingCart();
        cart.addProducts(new Product("Sunscreen", 700));
        cart.addProducts(new Product("Hand Bag", 1500));
        cart.addProducts(new Product("Hair Scrub", 50));
        cart.addProducts(new Product("Sanitizer", 30));

        cart.generateInvoice();
        cart.saveToDB();
    }
}
