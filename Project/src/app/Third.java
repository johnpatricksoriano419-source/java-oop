package app;

import java.util.Scanner;
import models.Student;

public class Third {
       public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            Student[] student = new Student[3];
               
             for(int i = 0; i < student.length; i++){
                   student[i] = new Student();

                   System.out.println("===== STUDENT 1" + (i + 1) + "============") ;
                      
                    System.out.println("ENTER YOUR NAME :");
                    student[i].name = input.nextLine();

                     System.out.println("ENTER YOUR ID :");
                     student[i].studentId = input.nextLine();

                     System.out.println("ENTER YOUR COURSE :");
                     student[i].course = input.nextLine();

                      System.out.println("ENTER YOUR YEAR :");
                     student[i].year = input.nextInt();

                     System.out.println("ENTER YOUR GWA :");
                     student[i].gwa = input.nextDouble();

                     input.nextLine();
             }
             for(int i = 0; i < student.length; i++){
                student[i].printInfo();
                student[i].isPasssing();
                student[i].printStatus();
             }
             input.close();
       }
}
