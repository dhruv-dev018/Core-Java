package OOPsRevision;


   abstract  class Aeroplane2 {
    public abstract void fly();
    public abstract void takeOff();
}
class CargoPlane2 extends Aeroplane2 {
    @Override
    public void  fly() {
        System.out.println("CargoPlane2 is Flies");
    }

    @Override
    public  void takeOff() {
        System.out.println("CragPlane2 required more run way to takeOFF");
    }
}

class FighterPlane2 extends Aeroplane2 {
    @Override
    public void fly() {
        System.out.println("FighterPlane2 is Flies");
    }

    @Override
    public void takeOff() {
        System.out.println("FighterPlane2 required shorter run way to takeOFF");
    }
}
class PassengerPlane2 extends Aeroplane2 {
    @Override
    public void fly() {
        System.out.println("PassengerPlane2 is Flies");
    }

    @Override
    public void takeOff() {
        System.out.println("PassengerPlane2 required Medium run way to takeOFF");
    }
}
class AirPort2{
    public void permit(Aeroplane2 plane){
        plane.fly();  // 1 : M -> polymorphism
        plane.takeOff();
    }
}

public class Abstraction {
    static void main(String[] args) {
        AirPort2 airPort2 = new AirPort2();
        airPort2.permit(new PassengerPlane2());
        airPort2.permit(new FighterPlane2());
        airPort2.permit(new CargoPlane2());

    }
}
