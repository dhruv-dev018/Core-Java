package LooseCoupling;

public class App {
    static void main(String[] args) {

        // dependency injection -> Injecting dependent object into a target object from outside called dependency injection

        // setter   injection -> Injecting dependent object into a target object through setter is called setter dependency injection

        // constructor injection -> Injecting dependent object into a target object through Constructor is called constructor injection




        Flipkart flipkart = new Flipkart(new BlueDart()); // Target class
//        flipkart.setDeliver(new BlueDart()); // setter Injection
        flipkart.setDeliver(new Fedex() );    // setter injection
        boolean status = flipkart.deliver();
        if(status)
            System.out.println("Order is Delivered Successfully");
        else
            System.out.println("Order is not  Delivered ");
    }
}
