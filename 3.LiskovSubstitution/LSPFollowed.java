import java.util.*;

// Deposit inteface: Only allows deposit
interface DepositOnlyAccount{
    void deposit(double Value);
}

// WithdrawableAccount interface: allows withdraw as well as deposit
interface WithdrawableAccount extends DepositOnlyAccount{
    void withdraw(double Value);
}

class SavingAccount implements WithdrawableAccount{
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

class CurrentAccount implements WithdrawableAccount{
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


class FixedTermAccount implements DepositOnlyAccount{
    private double balance;

    @Override
    public void deposit(double amount){
        balance += amount;

        System.out.printf("Amount %f deposited. \n Current balance : %f \n", amount, balance);
    }
}


class BankClient{
    private List<DepositOnlyAccount> depositOnlyAccounts;
    private List<WithdrawableAccount> withdrawableAccounts;

    public BankClient(List<DepositOnlyAccount> depositOnlyAccounts, List<WithdrawableAccount> withdrawableAccounts){
        this.depositOnlyAccounts = depositOnlyAccounts;
        this.withdrawableAccounts = withdrawableAccounts;
    }

    public void processTransactions(){
        for(WithdrawableAccount acc: withdrawableAccounts){
            acc.deposit(2000);
            acc.withdraw(500);
        }
        for(DepositOnlyAccount acc: depositOnlyAccounts){
            acc.deposit(5000);
        }
    }
}
public class LSPFollowed {
    public static void main(String[] args){
         List<WithdrawableAccount> withdrawableAccounts = new ArrayList<>();
        withdrawableAccounts.add(new SavingAccount());
        withdrawableAccounts.add(new CurrentAccount());

        List<DepositOnlyAccount> depositOnlyAccounts = new ArrayList<>();
        depositOnlyAccounts.add(new FixedTermAccount());

        BankClient client = new BankClient(depositOnlyAccounts, withdrawableAccounts);
        client.processTransactions();
    }
}
