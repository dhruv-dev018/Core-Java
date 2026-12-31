package OOPsRevision;

interface  ITelusko {
    default void display() {
        System.out.println("Telusko Interface Default method ");
    }
    void show ();// public abstract void show();

    static void course(){
        System.out.println("Telusko have java and spring-boot course ");
    }

}

interface A {
    void show ();
}
class Aliens implements  ITelusko , A{

    @Override
    // it will consider  both one
    public void show() {
        System.out.println("Show Method Implements in Aliens Class");
    }


    @Override
    public void display() {
        System.out.println("Telusko  Override  Default method of Interface (ITelusko) ");
    }
}

public class Abstraction4 {
    static void main(String[] args) {

        ITelusko telusko = new Aliens();
        telusko.display();
        telusko.show();

        ITelusko.course();


        A a = new Aliens();
        a.show();

    }
}
