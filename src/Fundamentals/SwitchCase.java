package Fundamentals;

import java.util.Scanner;

public class SwitchCase {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number :");
        int a = scanner.nextInt();
        System.out.println("Enter the second number :");
        int b = scanner.nextInt();
        System.out.println("Enter the operator :");
        String operator = scanner.next();

        switch (operator){
            case "+" :
                System.out.println(a+b);
                break;
            case "-" :
                System.out.println(a-b);
                break;
            case "*" :
                System.out.println(a*b);
                break;
            case "/":
                System.out.println(a/b);
                break;
            case "%":
                System.out.println(a%b);
                break;
            default:
                System.out.println("Invalid Operator");
        }
    }
}
