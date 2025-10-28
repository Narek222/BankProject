import java.util.ArrayList;

public class BankSystem {
    public static void main(String[] args) {
     ArrayList<BankAccount> accounts = new ArrayList<>();

     BankAccount account1 = new SavingsAccount("4454300068092152","Gevorg",500000);
     BankAccount account2 = new CreditAccount("4454630115220306","Armen",-15000);


     accounts.add(account1);
     accounts.add(account2);

     System.out.println("Initial accounts");
     for (BankAccount account : accounts){
      account.displayInfo();
     }

     System.out.println("Transactions");
     for (BankAccount account : accounts){
      account.deposit(35000);
      account.withdraw(15000);
     }

     System.out.println("Card to Card transfer");
     account1.transfer(account2,100000);

     System.out.println("Final accounts");
     for (BankAccount account : accounts){
      account.displayInfo();
     }
    }
}


