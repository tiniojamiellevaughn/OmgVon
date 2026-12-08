/*
* Student Name: Jamielle Vaughn Tinio
* Course: BSIT
* Activity: Java Methods and Grade Computation
* Exercise: Gradecompm
* Description: Reads student details and 3 grades, computes the average, letter grade
and remarks using methods, and displays the result.
*/

import java.util.Scanner;
 
public class Gradecompm {
   public static double getAverage(double gr1, double gr2, double gr3) {
       double ave = (gr1 + gr2 + gr3) / 3;
       return ave;
   }
   public static String getRemarks(double ave) {
       String remarks;
       if (ave >= 60) {
           remarks = "Passed";
       } else {
           remarks = "Failed";
       }
       return remarks;
   }
   // Student Information Method with Parameters
   public static void studInfo(String num, String name, String course, String year) {
       System.out.println("Student Number  :" + num);
       System.out.println("Student Name    :" + name);
       System.out.println("Course          :" + course);
       System.out.println("Year Level      :" + year);
   }
   // Letter Grade Method with Parameter
   public static String getEquiv(double ave) {
       String letter;
       if (ave >= 90) {
           letter = "A";
       } else if (ave >= 83) {
           letter = "B";
       } else if (ave >= 75) {
           letter = "C";
       } else if (ave >= 60) {
           letter = "D";
       } else {
           letter = "F";
       }
       return letter;
   }
   public static void displayResult(double tempAve) {
       double a = tempAve;
       String remarks = getRemarks(a);
       String letter = getEquiv(a);
       System.out.printf("Average is      : %.2f%n", a);
       System.out.println("Letter Grade is :" + letter);
       System.out.println("Remarks         :" + remarks);
   }
 
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.print("Enter Student Number: ");
       String num = sc.nextLine();

       System.out.print("Enter Student Name: ");
       String name = sc.nextLine();

       System.out.print("Enter Course: ");
       String course = sc.nextLine();

       System.out.print("Enter Year Level: ");
       String year = sc.nextLine();

       System.out.println("--------------------------------");
       studInfo(num, name, course, year);
       System.out.println("--------------------------------");

       System.out.println("Enter Grades:");
       System.out.print("Grade 1         : ");
       double grade1 = sc.nextDouble();
       System.out.print("Grade 2         : ");
       double grade2 = sc.nextDouble();
       System.out.print("Grade 3         : ");
       double grade3 = sc.nextDouble();
       
       System.out.println("--------------------------------");
       double a = getAverage(grade1, grade2, grade3);
       displayResult(a);
       System.out.println("--------------------------------");
       sc.close();
   }
}
