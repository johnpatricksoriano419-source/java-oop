package app;

import java.util.Scanner;
import models.Product;

public class Fourth {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         Product[] products = new Product[3];
                for(int i = 0; i < products.length; i++){
                    System.out.println("=============PRODUCT " + (i + 1) + "=========");
                    

                    System.out.println("ENTER NAME :");
                    String productName = input.nextLine();

                    System.out.println("ENTER PRICE :");
                    double price = input.nextDouble();
                    input.nextLine();

                    System.out.println("ENTER QUANTITY:");
                    int quantity = input.nextInt();
                    input.nextLine();

                    System.out.println("ENTER CATEGORY :");
                    String category = input.nextLine();

                    products[i] = new Product(productName,price,quantity,category);
                }
                 for (int i = 0; i < products.length; i++) {
                    System.out.println("\n===== PRODUCT " + (i + 1) + " INFO =====");
                     products[i].printInfo();
                         System.out.println("Discount (10%): " + products[i].applyDiscount(10));
}
                  
                
             
                   
          
           
           input.close();
    }
}
