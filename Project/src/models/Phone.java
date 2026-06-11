
package models;

public class Phone {
   public String brand;
   public String model;
    public int battery;
    public boolean isOn;


      public void turnOn(){
             isOn = true;
             System.out.println("PHONE IS ON");
      }

      public void turnOff(){
            isOn = false;
            System.out.println("PHONE IS OFF");
      }


      public void chargeBattery() {
             battery += 10;
             System.out.println("BATTERY " + battery);
      }

      public void useBattery() {
         battery -= 10;
         System.out.println("BATTERY " + battery);
      }

      public void printInfo() {
           System.out.println("THE BRAND IS " + brand);
            System.out.println("THE MODEL OF YOUR PHONE IS :" + model);
             System.out.println("THE BATTERY OF YOUR PHONE IS :" + battery);
              System.out.println("THE BATTERY OF YOUR PHONE :" + isOn);
      }
}
