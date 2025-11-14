// package LSPRules.PropertiesRules;

// Class Invariant of a parent class Object should not be broken by child class Object.
// Hence child class can either maintain or strengthen the invariant but never narrows it down.

// Invariant: Balance cannot be negative

class BankAccount{
    protected double balance;

    public BankAccount(double b){
        if(b<0){
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        balance = b;
    }

    public void withdraw(double amount){
        if(balance-amount<0){
            throw new RuntimeException("Insufficient balance");
        }
        balance -= amount;
        System.out.println(amount +"Rs withdrawn, remaining balance: "+balance);

    }
}

class CheatAccount extends BankAccount{
    public CheatAccount(double b){
        super(b);
    }

    @Override
    public void withdraw(double amount){
        balance -= amount; //LSP Break, negative balance allowed
        System.out.println(amount +"Rs withdrawn, remaining balance: "+balance);

    }
}
public class ClassInvariant {
    public static void main(String[] args){
        BankAccount bankAccount = new BankAccount(1000);
        bankAccount.withdraw(200);

        CheatAccount cheatAccount = new CheatAccount(0);
        cheatAccount.withdraw(2000);
    }
}
