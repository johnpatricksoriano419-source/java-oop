package models;

public class Product{
   public String productName;
   public double price;
   public int quantity;
   public String category;

     public Product(){
        productName = "unknown";
        price = 0.0;
        quantity = 0;
        category = "unknown";
     }
    //CONSTRUCTOR
     public Product( String productName, double price, int quantity, String category){
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.category  = category;
     }

     public double getTotalValue(){
           return price * quantity;
     }

     public boolean isAvailable(){
       if( quantity > 0){
          return true;
       }else{
         return false;
       }
     }

     public double applyDiscount(double percent){
         return price -= price * percent / 100;
         
     }
     
     public void printInfo(){
          System.out.println("PRODUCT :" + productName);
            System.out.println("PRODUCT :" + price);
              System.out.println("PRODUCT :" + quantity);
                System.out.println("PRODUCT :" + category);
                  System.out.println("PRODUCT :" + getTotalValue());
                     System.out.println("PRODUCT :" + isAvailable());
     }
   }

