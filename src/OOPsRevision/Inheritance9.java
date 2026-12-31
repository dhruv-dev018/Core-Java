package OOPsRevision;

class AeroPlane{
    public void fly(){
        System.out.println("AeroPlane is flying");
    }
    void takeOff(){
        System.out.println("AeroPlane is TakeOff");
    }

    public Animals planeCanTake(){
        return new Animals();
    }

}




class FighterPlane extends AeroPlane{
    @Override
    // Parameters are must be same
    public void fly() {
        System.out.println("FighterPlane is flying");
    }

    @Override
    // increase visibility
    public void takeOff() {
        System.out.println("fighterPlane required more run way to takeoff ");
//        return 1;
    }
    // we can not change the return type


    // co-variant return type are allowed ( is -A relationShip)
    @Override
    public Dog planeCanTake() {
        return  new Dog();
    }
}

public class Inheritance9 {
    static void main(String[] args) {
        FighterPlane fighterPlane1 = new FighterPlane();
        fighterPlane1.fly();
        fighterPlane1.takeOff();
    }



}
