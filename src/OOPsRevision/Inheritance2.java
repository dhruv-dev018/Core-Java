package OOPsRevision;

class Human { // extends Object class - > inherited by default
    int age;
    void display(){
        System.out.println("Human are intelligent");
    }
}
class Employee1 extends  Human{

}


//class Students extends  Human{  // multiple inheritance is not possible
//
//}

class Students1 extends Employee1{ // Multi level  or hierarchy inheritance is possible

}



public class Inheritance2 {
    static void main(String[] args) {
      Human human = new Human();
      human.display();
      Employee1 employee1 = new Employee1();
      employee1.display();
      Students1 student1 = new Students1();
      student1.display();
    }
}
