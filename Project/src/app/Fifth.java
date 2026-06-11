package app;

import java.util.Scanner;
import models.BankAccount;

public class Fifth {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        BankAccount Bank = new BankAccount();
    
        BankAccount[] bankAccount = new BankAccount[2];

            for(int i = 0; i < bankAccount.length; i++){
                     System.out.println("=============ACCOUNT " + (i + 1) + "=========");

                     System.out.println("ENTER NAME :" );
                     String name = input.nextLine();

                     System.out.println("ENTER ACCOUNT NUMBER :" );
                     String accountNumber = input.nextLine();
                    

                     System.out.println("ENTER BALANCE :");
                     double balance = input.nextDouble();
                     input.nextLine();

                     System.out.println("ENTER TYPE :" );
                     String accountType = input.nextLine();

                     bankAccount[i] = new BankAccount(name, accountNumber, balance , accountType);
            }
            // Default account
System.out.println("\n===== DEFAULT ACCOUNT =====");
Bank.printInfo();

// Print loop — para sa 2 accounts
for (int i = 0; i < bankAccount.length; i++) {
    System.out.println("\n===== ACCOUNT " + (i + 1) + " INFO =====");
    bankAccount[i].printInfo();

    System.out.println("Deposited! New Balance: " + bankAccount[i].deposit(1000));
    System.out.println("Withdrawn! New Balance: " + bankAccount[i].withdraw(500));
    System.out.println("Current Balance: " + bankAccount[i].getBalance());
    bankAccount[i].deactivate();
}
        input.nextLine();
    }
}

