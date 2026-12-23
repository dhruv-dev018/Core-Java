package Fundamentals;

public class IncrDecr {
    static void main(String[] args) {
        int a = 7;
        a = a + 1;
        System.out.println(a);
        int b = 7;
        b++;
        System.out.println(b);

        int c = 2;
        int d = c++ + c-- - --c + c + ++c - --c  ;
            //   2  + 3  -1 + 1 + 2 - 1
        System.out.println(c); //1
        System.out.println(d);// 8



    }
}
