package OOPsRevision;

class Student{
    int id ; // instance variable default value are initialized

    void info(){
        double avg = 8.3;// local variable default value are not  initialized
        System.out.println(id +" "+avg);
    }
}

public class Oops1 {
    static void main(String[] args) {

        Student student = new Student();
        student.info();

    }
}
