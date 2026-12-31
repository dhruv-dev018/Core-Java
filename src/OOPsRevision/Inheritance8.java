package OOPsRevision;

class  Animals{
    static int age;
   static void display(){
       age= 16;
       System.out.println("Animals Static Method");
   }
}

class Dog extends  Animals{

    // static method do not override they hide the inherited static method
    static void display(){
        System.out.println("Dog Static Method");
    }
}

public class Inheritance8 {
    static void main(String[] args) {
        Dog dog = new Dog();
        dog.display();
        Dog.display();

        Animals animals = new Dog();
        animals.display();


    }
}
