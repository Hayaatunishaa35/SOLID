// Method Argument Rule : 
// Subtype method arguments can be identical or wider than the supertype
// Java enforces this by requiring the same method signature for overrides


// package LSPRules.SignatureRules;

import java.util.*;
public class MethodArgumentRule{
    public static void main(String[] args){
        Parent p = new Parent();
        Child c = new Child();

        Client client1 = new Client(p);
        client1.printMsg();

        Client client2 = new Client(c);
        client2.printMsg();

    }

}

class Parent{
    public void print(String msg){
        System.out.println("Parent method msg -" + msg);
    }
}

class Child extends Parent{
    @Override
    public void print(String msg){
        System.out.println("Child method msg -" + msg);
    }
}

class Client{
    private Parent p;

    public Client(Parent p){
        this.p = p;
    }

    public void printMsg(){
        p.print("Hello");
    }
}


