package models;

public class BankAccount {
  public String accountName;
   public String accountNumber;
    public double balance;
     public String accountType;
      public  boolean isActive;

         public BankAccount(){
            accountName = "unknown";
            accountNumber = "unknown";
            balance = 0;
            accountType = "unknown";
            isActive = false;
          }
          //Constructor
          public BankAccount(String accountName,  String accountNumber,   double balance,   String accountType){
               this.accountName = accountName;
               this.accountNumber = accountNumber;
               this.balance = balance;
               this.accountType = accountType;
               this.isActive = true;
          }
       //Methods
        public double deposit(double amount){
            double new_balance = balance += amount;
              return new_balance; 
        }
      
       public double withdraw(double amount){
               if(amount > balance){
                    System.out.println("Insufficient balance!");
                    return balance;
               }else{
                 balance-= amount;
                    System.out.println("Withdrawn! New Balance: " + balance);
                    return balance;
               }
                
       }

       public double getBalance() {
          return balance;
       }

       public boolean deactivate(){
          if(isActive){
             System.out.println("Account activated!");
              return true;
          }else{
              System.out.println("Account deactivated!");
              return false;
          }
       }
         
       public void printInfo(){
         System.out.println("ACCOUNT NAME :" + accountName);
          System.out.println("ACCOUNT NUMBER :" + accountNumber);
           System.out.println("BALANCE :" + balance);
            System.out.println("ACCOUNT TYPE :" +accountType);
             System.out.println("IS ACTIVE? " + isActive);
              System.out.println("WITHDRAW :" + deposit(balance));
               System.out.println("DE ACTIvate :" + deactivate());

       }
} 