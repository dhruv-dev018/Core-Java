package Fundamentals;

public class LogicalOperators {
    static void main(String[] args) {
        boolean result  = (10 >= 8) && (10 <= 12) && (10 != 9);
        System.out.println(result); // true
        boolean result1 = (10 >= 7) && (10 == 10) && (10 != 10);
        System.out.println(result1); // false

        boolean result2 = ( 10 >=7) | (10 != 10)  | (10 <9) || (2 == 5);
        System.out.println(result2); // true

        boolean result3 =  (10 != 10)  | (10 <9) || (2 == 5);
        System.out.println(result3); // false
    }
}
