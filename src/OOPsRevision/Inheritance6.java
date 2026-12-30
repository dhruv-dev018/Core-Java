package OOPsRevision;
class Parent1 {
    int a, b;
    Parent1(){
        this.a = 10;
        this.b = 15;
        System.out.println("Zero Pram Parent Constructor");
    }

    Parent1(int a, int b){
        this.a = a;
        this.b = b;
        System.out.println("Parm Parent Constructor");
    }
}

class Child1 extends Parent1 {
    int x, y;

    Child1(int x, int y) {
        this();
        this.x = x;
        this.y = y;
        System.out.println(" Pram Child Constructor");
    }

    Child1() {
        super(10,20);
        this.x = 4;
        this.y = 5;
        System.out.println("Zero Pram Child Constructor");
    }

    void display(){
        System.out.println("a :"+a);
        System.out.println("b :"+b);
        System.out.println("x :"+x);
        System.out.println("y :"+y);
    }
}
public class Inheritance6 {
    static void main(String[] args) {

        Child1 child = new Child1(18,45);
        child.display();
    }
}





