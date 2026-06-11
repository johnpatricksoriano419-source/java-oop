
package models;

public class Car {

      public String brand;
       public String model;
       public int year;
       public int speed;
       public boolean isRunning;

          public void startCar(){
              isRunning = true;
              System.out.println("CAR STARTED");
          }

          public void accelerate(){
                   speed += 10;
                   System.out.println("THE SPEED IS: " + speed);
          }

          public void brake(){
            speed -= 10;
            System.out.println("THE SPEED WHEN BRAKING: " + speed);
          }

          public void printInfo(){
               System.out.println("THE BRAND IS :" + brand);
                System.out.println("THE MODEL IS :" + model);
                 System.out.println("THE YEAR IS :" + year);
                   System.out.println("THE SPEED IS :" + speed);
                    System.out.println("THE CAR IS RUNNING?" + isRunning);
          }
      
}
