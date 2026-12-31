package OOPsRevision;
interface Calculator {
    void add();  // public abstract   void add();
    void sub();  // public abstract   void sub();

}

class MyCalc implements  Calculator{
    @Override
    public void add() {
      int a = 10;
      int b = 10;
      int res = a+b;
      System.out.println(res);
    }

    @Override
    public void sub() {
        int a = 40;
        int b =10;
        int res = a -b;
        System.out.println(res);

    }
}

public class Abstraction3 {
    static void main(String[] args) {
    Calculator calculator = new MyCalc();
    calculator.add();
    calculator.sub();
    }
}
