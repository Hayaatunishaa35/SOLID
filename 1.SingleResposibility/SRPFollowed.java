
import java.util.*;

class Product{
    public String name;
    public int price;

    public Product(String name, int price){
        this.name = name;
        this.price = price;
    }
}

// 1. ShoppingCart: Only responsible for Cart related business logic.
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
}

// 2. ShoppingCartPrinter: Only responsible for printing invoices
class ShoppingCartPrinter {
    private ShoppingCart cart;

    public ShoppingCartPrinter(ShoppingCart cart) {
        this.cart = cart;
    }

    public void generateInvoice(){
        System.out.println("Invoice");
        System.out.println("Products    Price");
        for(Product p: cart.getProducts()){
            System.out.println(p.name+ "   "+p.price);
        }
        System.out.println("Total: " + cart.calculateTotalPrice());
    }
}

// 3. ShoppingCartStorage: Only responsible for saving cart to DB
class ShoppingCartStorage {
    private ShoppingCart cart;

    public ShoppingCartStorage(ShoppingCart cart) {
        this.cart = cart;
    }

    public void saveToDB(){
        System.out.println("Data saved in DB");
        cart.getProducts();
    }
}

public class SRPFollowed {
    public static void main(String[] args){
        ShoppingCart cart = new ShoppingCart();
        cart.addProducts(new Product("Sunscreen", 700));
        cart.addProducts(new Product("Hand Bag", 1500));
        cart.addProducts(new Product("Hair Scrub", 50));
        cart.addProducts(new Product("Sanitizer", 30));

        ShoppingCartPrinter invoice = new ShoppingCartPrinter(cart);
        invoice.generateInvoice();

        ShoppingCartStorage storeToDB = new ShoppingCartStorage(cart);
        storeToDB.saveToDB();
    }
}
