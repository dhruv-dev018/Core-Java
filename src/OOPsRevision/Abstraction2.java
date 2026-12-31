package OOPsRevision;

class Car{
    public final  void carryPassenger(){
        System.out.println("Car carry the Passengers");
    }
}
class Ford extends Car{

}

public class Abstraction2 {
    static void main(String[] args) {

        Ford ford = new Ford();
        ford.carryPassenger();
    }
}
