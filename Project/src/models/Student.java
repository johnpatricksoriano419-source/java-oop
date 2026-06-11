
package models;

//CLASSES AND OBJECT
public class Student{
       public  String name;
       public  String studentId;
       public  String course;
       public  int year;
       public  double gwa;

       public void printInfo() {
            System.out.println(" YOUR NAME IS: " + name);
              System.out.println(" YOUR STUDENT_ID IS: " + studentId);
                System.out.println(" YOUR COURSE IS: " + course);
                  System.out.println(" YOUR YEAR IS: " + year);
                    System.out.println(" YOUR GWA IS: " + gwa);
   }

   public boolean isPasssing(){
         if(gwa <= 3.00){
             return true;
         }else{
            return false;
         }
   }
    public void printStatus(){
        if(gwa <= 3.00){
            System.out.println("PASSING");
        }else{
            System.out.println("FAILED");
        }
    }
}
   