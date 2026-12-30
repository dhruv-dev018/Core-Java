package OOPsRevision;

class  Phone{
    void display(){
        System.out.println("Inherited Method");
    }
    void show(){
        System.out.println("Inherited Method");
    }
}
class AndroidPhone extends  Phone{
    @Override
    void show() {
        System.out.println("Overridden Method");
    }
    void view(){
        System.out.println("Specialized Method ");
    }
}


public class Inheritance4 {
    static void main(String[] args) {

        Phone phone = new AndroidPhone(); // Upcasting // polymorphism
        phone.display(); // Inherited
        phone.show(); // overridden
        ((AndroidPhone) phone).view(); // downcast so use - > specialized

    }
}
