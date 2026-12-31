package LooseCoupling;

// BlueDart Dependent object
public class BlueDart implements  IDelivery{
    @Override
    public boolean deliverTheProduct(double amount) {
        System.out.println("The Product is Deliver by BlueDart and Amount paid is : "+amount);
        return true;
    }
}
