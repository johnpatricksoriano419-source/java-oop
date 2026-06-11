
package app;

import models.Car;
import java.util.Scanner;
public class Main{
  public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

            System.out.print("===== CAR 1 =====");

      Car[] cars = new Car[2];
      

                for(int i = 0; i < cars.length; i++){
                    cars[i] = new Car();
                    System.out.println("========CAR " + (i + 1) + "==========");


                    System.out.print("ENTER CAR BRAND:");
                    cars[i].brand = input.nextLine();

                    System.out.print("ENTER CAR MODEL:");
                    cars[i].model = input.nextLine();


                    System.out.print("ENTER CAR YEAR:");
                    cars[i].year = input.nextInt();
                    input.nextLine();
                }

                for(int i = 0; i < cars.length; i++){
                     System.out.println("\n===== CAR " + (i + 1) + " INFO =====");
                       cars[i].startCar();
                       cars[i].accelerate();
                       cars[i].brake();
                       cars[i].printInfo();
                }
             input.close();
  }

    
}
