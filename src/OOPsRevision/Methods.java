package OOPsRevision;

class  Calc{
    int num1 , num2 , result ;

    int add(int n1 , int n2){
        num1 = n1;
        num2 = n2;
        result = num1 + num2;
        return  result;
    }
}

public class Methods {
    static void main(String[] args) {
        Calc calc = new Calc();
        int result = calc.add(10,67);
        System.out.println(result);
    }
}
