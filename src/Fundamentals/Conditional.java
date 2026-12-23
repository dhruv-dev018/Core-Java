package Fundamentals;

import java.util.Scanner;

public class Conditional {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age :");
        int age = sc.nextInt();

       if (age >= 13 && age <= 17){
           System.out.println("You are teenager");
       }
       else if ( age <13){
           System.out.println("You are child");
       }
       else{
           System.out.println("you are adult");
       }
    }
}
