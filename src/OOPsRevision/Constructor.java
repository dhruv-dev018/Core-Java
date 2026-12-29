package OOPsRevision;

class Employees{
    private  int id;
    private  String name;

    // special setter
    Employees(int id , String name ){
        this.id = id;
        this.name = name;
        System.out.println("Param Constructor");
    }
    // special Setter
    Employees (){
        System.out.println("Zero Param Constructor");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }
}

public class Constructor {
    static void main(String[] args) {

        Employees employee1 = new Employees();
        employee1.setName("XYZ");
        employee1.setId(1);
        System.out.println(employee1.getName());
        System.out.println(employee1.getId());
        System.out.println("*************************************************");
        Employees employee2 = new Employees(2,"ABC");
        System.out.println(employee2.getName());
        System.out.println(employee2.getId());


    }
}
