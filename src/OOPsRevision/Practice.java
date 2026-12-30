package OOPsRevision;

import java.util.Scanner;

class Farmer{
    float principleAmount;
    int time;
    float simpleInterest;
    static float rateOfInterest;

    static
    {
        rateOfInterest = 5.3f;
    }

    void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter The Loan Amount Required :");
        principleAmount = scanner.nextFloat();
        System.out.println("Enter The Time Duration in Months :");
        time = scanner.nextInt();
    }
    void  calculateSI(){
        simpleInterest = (principleAmount*time*rateOfInterest)/100.0f;
        System.out.println("Your Simple Interest is  : "+simpleInterest);
    }
}

public class Practice {
    static void main(String[] args) {


        System.out.println("Farmer Loan App");
        System.out.println("Farmer 1:");
        Farmer farmer1 = new Farmer();
        farmer1.input();
        farmer1.calculateSI();

        System.out.println("Farmer 2:");
        Farmer farmer2 = new Farmer();
        farmer2.input();
        farmer2.calculateSI();

        System.out.println("Farmer 3:");
        Farmer farmer3 = new Farmer();
        farmer3.input();
        farmer3.calculateSI();


    }
}
