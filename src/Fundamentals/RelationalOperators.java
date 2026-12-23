package Fundamentals;

public class RelationalOperators {
    static void main(String[] args) {

        System.out.println(4 < 5); // true
        System.out.println(5 > 6); // false
        System.out.println(6 >= 5); // true
        System.out.println( 5 != 7); // true
        System.out.println( 5 == 5); // true
        System.out.println(3 <= 4); // true

        // compound assign
        int a = 5;
        a *= 2;
        System.out.println(a); // 10
        a %= 3;
        System.out.println(a); // 1
        a -= 5;
        System.out.println(a); // -4
    }
}
