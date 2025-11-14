// package LSPRules.SignatureRules;

// Exception Rule:
// A subclass should throw fewer or narrower exceptions 
// (but not additional or broader exceptions) than the parent.
// Java enforces this only for checked Exceptions.

class Parent{
    public void exceptionMethod() throws RuntimeException{
        throw new RuntimeException("Parent error");
    }
}

class Child extends Parent{
    @Override
    public void exceptionMethod() throws ArithmeticException{
        throw new ArithmeticException("Child error");
    }
}

class Client{
    private Parent p;

    public Client(Parent p){
        this.p = p;
    }

    public void callException(){
        try{
            p.exceptionMethod();
        }
        catch(RuntimeException e){
            System.out.println(e.getMessage());
        }
    }
}

public class ExceptionRule {
    public static void main(String[] args){
        Parent p = new Parent();
        Child c = new Child();

        Client client1 = new Client(p);
        client1.callException();

        Client client2 = new Client(c);
        client2.callException();
    }
}
