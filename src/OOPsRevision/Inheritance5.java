package OOPsRevision;
class  Parent{
   int a, b;
   Parent(){
       this.a = 10;
       this.b = 15;
       System.out.println("Zero Pram Parent Constructor");

   }

   Parent(int a, int b){
       this.a = a;
       this.b = b;
       System.out.println("Parm Parent Constructor");
   }
}

class  Child extends Parent1 {
    int x, y;

    Child(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println(" Pram Child Constructor");
    }

    Child() {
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
public class Inheritance5 {
    static void main(String[] args) {

        Child1 child = new Child1();
        child.display();
    }
}
