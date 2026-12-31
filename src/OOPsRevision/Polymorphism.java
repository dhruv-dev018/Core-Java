package OOPsRevision;

class Aeroplane1 {
    void fly(){
        System.out.println("Aeroplane is Flies");
    }
    void takeOff(){
        System.out.println("Aeroplane is take OFF");
    }
}
class CargoPlane extends Aeroplane1 {
    @Override
    void fly() {
        System.out.println("CargoPlane is Flies");
    }

    @Override
    void takeOff() {
        System.out.println("CragPlane required more run way to takeOFF");
    }
}

class FighterPlane1 extends Aeroplane1 {
    @Override
    void fly() {
        System.out.println("FighterPlane1 is Flies");
    }

    @Override
    void takeOff() {
        System.out.println("FighterPlane1 required shorter run way to takeOFF");
    }
}
class PassengerPlane extends Aeroplane1 {
    @Override
    void fly() {
        System.out.println("PassengerPlane is Flies");
    }

    @Override
    void takeOff() {
        System.out.println("PassengerPlane required Medium run way to takeOFF");
    }
}
class AirPort{
    public void permit(Aeroplane1 plane){
        plane.fly();  // 1 : M -> polymorphism
        plane.takeOff();
    }
}


public class Polymorphism {
    static void main(String[] args) {
//     CargoPlane  cargoPlane = new CargoPlane();
//     FighterPlane1 fighterPlane1 = new FighterPlane1();

//     cargoPlane.fly();
//     cargoPlane.takeOff();
//
//     fighterPlane1.fly();
//     fighterPlane1.takeOff();


//        1 : M ==> polymorphism
        AirPort airPort = new AirPort();
        airPort.permit(new CargoPlane());
        airPort.permit(new FighterPlane1());
        airPort.permit(new PassengerPlane());

    }
}
