// package LSPRules.SignatureRules;

// Return Type Rule : 
// Subtype overridden method return type should be either identical or narrower than the parent method's return type.
// This is also called return type covariance. Java supports this out of the box.

class Animal{

}

class Cat extends Animal{

}


class Parent{
    public Animal print(){
        System.out.println("Parent: returns Animal instance");
        return new Animal();
    }
}

class Child extends Parent{
    @Override
    public Animal print(){
        System.out.println("Child: returns Cat instance");
        return new Cat();
    }
}

class Client{
    private Parent p;

    public Client(Parent p){
        this.p = p;
    }

    public void printAnimal(){
        p.print();
    }
}

public class ReturnTypeRule {
    public static void main(String[] args){
        Parent p = new Parent();
        Child c = new Child();

        Client client1 = new Client(p);
        client1.printAnimal();

        Client client2 = new Client(c);
        client2.printAnimal();
    }
}
