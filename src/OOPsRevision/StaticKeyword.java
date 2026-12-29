package OOPsRevision;

class Demo2{
    static int a ;
    static
    {
        a = 10;
        System.out.println("Static Block1");
    }

}

public class StaticKeyword {
    static int b ;
    static
    {
        b = 10;
        System.out.println("Static Block2");
    }
    static void main(String[] args) {

        Demo2 demo2 = new Demo2();

    }
}
