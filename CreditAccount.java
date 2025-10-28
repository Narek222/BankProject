public class CreditAccount extends BankAccount{

    public CreditAccount(String accountNumber, String ownerName, double balance){
        super(accountNumber,ownerName,balance);
    }
    public void deposit(double amount){
        balance += amount;
        System.out.println(""+getOwnerName()+ " CreditAccount entered by " +amount+ " AMD: New balance` " +balance);
    }
    public void withdraw(double amount){
        double creditLimit = -50000;
        if (balance - amount >= creditLimit){
            balance -= amount;
            System.out.println(""+getOwnerName()+ " Withdrawal " +amount+ " Amd: New balance` " +balance);
        }
        else {
            System.out.println(""+getOwnerName()+ " Cannot be withdrawn " +amount+ " AMD: New balance` " +balance);
        }
    }
    @Override
    public void displayInfo(){
        System.out.println("CreditAccount: Mister` " +getOwnerName()+ ": Balance: " +balance);
    }
}
