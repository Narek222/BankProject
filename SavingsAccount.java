public class SavingsAccount extends BankAccount {
    public SavingsAccount(String accountNumber, String ownerName, double balance){
        super(accountNumber,ownerName,balance);
    }
    public void deposit(double amount) {
        balance += amount;
        System.out.println("" + getOwnerName() + " CreditAccount entered by " + amount + " AMD: New balance` " + balance);
    }
    public void withdraw(double amount){
        if (balance >= amount){
            balance -= amount;
            System.out.println(""+getOwnerName() + " Withdrawal " +amount+ "AMD: New balance: " +balance);
        }
        else {
            System.out.println(""+getOwnerName()+ " Cannot be withdrawn " +amount+ " AMD: The balance is not sufficient․");
        }
    }
    @Override
    public void displayInfo(){
        System.out.println("SavingsAccount: Mister` " +getOwnerName()+ ": Balance: " +balance);
    }
}
