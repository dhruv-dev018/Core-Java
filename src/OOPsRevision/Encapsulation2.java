package OOPsRevision;

class Employee{    //POJO -> Plane old java object
    private int id;
    private String name;
    private double salary;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class Encapsulation2 {
    static void main(String[] args) {

        Employee employee1 = new Employee();
        employee1.setId(1);
        employee1.setName("Dhruv");
        employee1.setSalary(999999.99);

        System.out.println(employee1.getId());
        System.out.println(employee1.getName());
        System.out.println(employee1.getSalary());

    }
}
