package OOPsRevision;

class Alien{ // POJO -> Plane Old Java Object
  private String name;
  private   int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class Encapsulation3 {
    static void main(String[] args) {
        Alien alien1 = new Alien();
        alien1.setName("XYZ");
        alien1.setAge(12);
        System.out.println(alien1.getName());
        System.out.println(alien1.getAge());

        System.out.println("*************************************************************");
        Alien alien2 = new Alien();
        alien2.setName("ABC");
        alien2.setAge(23);
        System.out.println(alien2.getName());
        System.out.println(alien2.getAge());
    }
}
