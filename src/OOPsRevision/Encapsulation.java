package OOPsRevision;

class Students{
   private int age; // instance variable or field or data member or properties

    // setter
     void setAge(int age) {
        this.age = age; // this keyword refers to currently running object or also handle shadow problem
    }

    // Getter
     int getAge() {
        return age;
    }
}


public class Encapsulation {
    static void main(String[] args) {


        Students student1 = new Students();
        student1.setAge(18);
        System.out.println(student1.getAge());


        Students student2 = new Students();
        student2.setAge(20);
        System.out.println(student2.getAge());

    }
}
