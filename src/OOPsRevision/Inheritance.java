package OOPsRevision;
// parent class // super class // base class
class Telusko{
    int age;
    void display(){
        System.out.println("Telusko has also Lunched DevOps with AWS course");
    }

    void course(){
        System.out.println("Telusko has live Course");
    }
}

// child class // derived class // sub class
class  Alien1 extends  Telusko{

    // disp - > inherited method

    @Override
    // Override Method
    void course() {
        System.out.println("Telusko has live ans Recording course");
    }

    // Special Method
    void show(){
        age = 10;
        System.out.println("Telusko age is  "+age);
    }
}

public class Inheritance {
    static void main(String[] args) {
      Alien1 alien1 = new Alien1();
      alien1.display();
      alien1.course();
      alien1.show();

    }
}
