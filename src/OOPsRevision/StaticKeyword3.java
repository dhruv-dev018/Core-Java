package OOPsRevision;

// WAP to count number of objects created

class Animal{
    private static int count = 0;
    String name;

    {
        count++;
    }
    Animal(){

    }

    public Animal(String name) {
        this.name = name;

    }

    static void totalNoObject(){
        System.out.println("Total Numbers Objects : "+count);
    }
}

public class StaticKeyword3 {
    static void main(String[] args) {

        Animal animal1 = new Animal();
        Animal animal2 = new Animal();
        Animal.totalNoObject();
        Animal animal3 = new Animal();
        Animal animal4 = new Animal();
        Animal.totalNoObject();

        Animal animal5 = new Animal("Dog");
        Animal animal6 = new Animal("Dog");
        Animal animal7 = new Animal("Dog");

        Animal.totalNoObject();

    }
}
