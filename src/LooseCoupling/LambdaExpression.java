package LooseCoupling;

@FunctionalInterface
interface ICalc{
    int add(int a , int b);

}




public class LambdaExpression {
    static void main(String[] args) {
//
        ICalc calc = (a,b)->{
            System.out.println("Add two number");
            return a+b;
        };

        ICalc calc1 = (int a , int b)->{
            System.out.println("Add two number");
           return a+b;
        };
        ICalc calc2 = (int a , int b)-> a+b;

        System.out.println(calc.add(10,8));
        System.out.println(calc1.add(18,19));
        System.out.println(calc2.add(2,7));


    }
}
