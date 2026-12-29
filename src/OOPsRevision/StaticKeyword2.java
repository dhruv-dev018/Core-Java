package OOPsRevision;

class Alpha{
    static int num1 ;
    int num2;

    static {
        num1 = 4;
        System.out.println("Static Block");
    }

    {
        num2 = 18;
        System.out.println("Java Block -> Initializer Block");
    }

    Alpha(){
        System.out.println("Constructor Alpha");
    }

    static void  display(){
        System.out.println("Static Method");
        System.out.println(num1);
    }

     void  display1(){
        System.out.println("Non - Static Method");
         System.out.println(num1);
         System.out.println(num2);
    }


}

public class StaticKeyword2 {
    static void main(String[] args) {
        System.out.println("Main Method");
        Alpha.display();

        Alpha alpha = new Alpha();
        alpha.display1();

    }
}
