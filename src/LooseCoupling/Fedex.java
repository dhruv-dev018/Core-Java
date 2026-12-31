package LooseCoupling;

// BlueDart Dependent object
public class Fedex implements IDelivery {
    @Override
    public boolean deliverTheProduct(double amount) {
        System.out.println("The Product is Deliver by FedEx and Amount paid is : "+amount);
        return true;
    }
}
