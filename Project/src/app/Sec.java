
package app;

import models.Phone;
import java.util.Scanner;

public class Sec {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
         Phone[] phones = new Phone[2];
             for(int i = 0; i < phones.length; i++){
                phones[i] = new Phone();
                System.out.println("============== INPUT 1" + (i+ 1) + " =====================");
                System.out.print("ENTER BRAND ");
                phones[i].brand = input.nextLine();

                System.out.print("ENTER MODEL ");
                phones[i].model = input.nextLine();

                System.out.print("ENTER BATTERY ");
                phones[i].battery = input.nextInt();

                input.nextLine();
             }

             for(int i = 0; i < phones.length; i++){
                     System.out.println("============== INFO" + (i+ 1) + " =====================");
                phones[i].turnOn();
                phones[i].turnOff();
                phones[i].chargeBattery();
                phones[i].printInfo();
             }
             input.close();
    }

}
