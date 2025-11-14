// package LSPRules.PropertiesRules;

class BankAccount{
    protected double balance;

    public BankAccount(double b){
        if(b<0){ throw new IllegalArgumentException("Balance cannot be negative");}
        this.balance = b;
    }

    // History constraint: withdraw should be allowed
    public void withdraw(double amount){
        if(balance-amount<0){
            throw new IllegalArgumentException("Low balance");
        }
        balance-=amount;
        System.out.println(amount +"Rs withdrawn, remaining balance: "+balance);
    }
}


class FixedDepositAccount extends BankAccount{
    public FixedDepositAccount(double b){
        super(b);
    }

    // LSP Break, History constraint not followed
    // Withdraw allowed in parent class is not allowed in subclass
    @Override
    public void withdraw(double amount){
        throw new RuntimeException("Withdraw not allowed in fixed deposite account");
    }
}


public class HistoryConstraint {
    public static void main(String[] args){

    }
}
