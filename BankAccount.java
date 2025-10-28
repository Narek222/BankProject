public abstract class BankAccount {
    private String accountNumber;
    private String ownerName;
    protected double balance;

    public BankAccount(String accountNumber, String ownerName, double balance){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public abstract void displayInfo();

    public void deposit(double amount) {
    }
    public void withdraw(double amount){
    }
    public void transfer(BankAccount receiver,double amount){
        System.out.println("Transfer started: " +getOwnerName()+ "-> " +receiver.getOwnerName());
        if (this.balance >= amount){
            this.withdraw(amount);
            receiver.deposit(amount);

            System.out.println("Transfer " +amount+ " AMD complected successfully");
        }
        else {
            System.out.println("Transfer failed: Insufficient founds on " +getOwnerName()+ " 's account");
        }
    }
}
