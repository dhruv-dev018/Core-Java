package OOPsRevision;

class  Parent2{
    int i = 10;
    void  display(){
        System.out.println("Display Method of Parent2 ");
    }

}

class Child2  extends  Parent2{
    int i = 20;
    @Override
    void  display(){
        System.out.println("Display Method of Child2 ");
        System.out.println("I :"+i);
        System.out.println("I :" +super.i);
    }

    void show(){
        System.out.println("Show the Method call of display");
        display();
        super.display();
    }

}
public class Inheritance7 {
    static void main(String[] args) {
     Child2 child2 = new Child2();
     child2.display();


    }
}
