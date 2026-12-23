package Fundamentals;

public class TypeCasting {
    static void main(String[] args) {
       byte n1 = 10;
       int n2 = n1;
        System.out.println(n2);// implicit typecasting

        float a  = 100.80f;
        int b = (int) a;
        System.out.println(b); // explicit typecasting => may be you loss of data(precision)

        int c = 17;
        byte d = (byte) c;
        System.out.println(d); // explicit typecasting => but no data loss




    }
}
