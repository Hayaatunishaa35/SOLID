// package SolidPrinciples.LSP;
import java.util.*;

// Account Interface
interface Account{
    void deposit(double amount);
    void withdraw(double amount);
}

class SavingAccount implements Account{
    private double balance;

    public SavingAccount(){
        balance = 0;
    }

    @Override
    public void deposit(double amount){
        balance += amount;

        System.out.printf("Amount %f deposited. \n Current balance : %f \n", amount, balance);
    }

    @Override
    public void withdraw(double amount){
        if (balance-amount>=0) {
            balance -= amount;
            System.out.printf("Amount %f withdrawn. \n Current balance : %f \n", amount, balance);
        }
        else{
            System.out.print("Insufficient amount in the account");
        }
    }
}

class CurrentAccount implements Account{
    private double balance;

    public CurrentAccount (){
        balance = 0;
    }

    @Override
    public void deposit(double amount){
        balance += amount;

        System.out.printf("Amount %f deposited. \n Current balance : %f \n", amount, balance);
    }

    @Override
    public void withdraw(double amount){
        if (balance-amount>=0) {
            balance -= amount;
            System.out.printf("Amount %f withdrawn. \n Current balance : %f \n", amount, balance);
        }
        else{
            System.out.print("Insufficient amount in the account");
        }
    }
}

class FixedTermAccount implements Account {
    private double balance;

    public FixedTermAccount() {
        balance = 0;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " in Fixed Term Account. New Balance: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException("Withdrawal not allowed in Fixed Term Account!");
    }
}

class BankClient {
    private List<Account> accounts;

    public BankClient(List<Account> accounts) {
        this.accounts = accounts;
    }

     public void processTransactions() {
        for (Account acc : accounts) {
            acc.deposit(1000);

            // Checking account type explicitly
            if (acc instanceof FixedTermAccount) {
                System.out.println("Skipping withdrawal for Fixed Term Account.");
            } else {
                try {
                    acc.withdraw(500);
                } catch (UnsupportedOperationException e) {
                    System.out.println("Exception: " + e.getMessage());
                }
            }
        }
    }
}

public class LSPFollowedWrongly {
    public static void main(String[] args) {
        List<Account> accounts = new ArrayList<>();
        accounts.add(new SavingAccount());
        accounts.add(new CurrentAccount());
        accounts.add(new FixedTermAccount());

        BankClient client = new BankClient(accounts);
        client.processTransactions();
    }
}
