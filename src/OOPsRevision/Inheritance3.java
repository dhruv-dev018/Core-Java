package OOPsRevision;
//class Humans extends Peoples{  // cyclic inheritance is not possible
//
//}
//class Peoples extends  Humans{ // cyclic inheritance is not possible
//
//}


class Books{
    Books(){
        System.out.println("Constructor of Book class");
    }
}

class JavaBook extends  Books{
    JavaBook(){
        super();// because  of super() method call to parent constructor or by default super() present whether we don't write
        System.out.println("Constructor of JavaBook class");
    }
}




public class Inheritance3 {
    static void main(String[] args) {
        JavaBook book = new JavaBook();

    }
}
