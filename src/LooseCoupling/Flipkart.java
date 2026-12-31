package LooseCoupling;

class Flipkart{
    private IDelivery iDelivery;

    public void setDeliver(IDelivery iDelivery) {
        this.iDelivery = iDelivery;
    }

    public Flipkart(IDelivery iDelivery) {
        this.iDelivery = iDelivery;
    }

    public Flipkart() {

    }

    public  boolean deliver(){
        return iDelivery.deliverTheProduct(447.9);
    }
}
