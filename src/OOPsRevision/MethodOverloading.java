package OOPsRevision;

class Addition{
    int add(int n1, int n2){
        return n1+n2;
    }
    int add(int n1, int n2 , int n3){
        return n1+n2+n3;
    }
    float add(float n1 , float n2){
        return  n1+n2;
    }
    double add(int n1 , int n2 , double n3){
        return n1 + n2 + n3;
    }
    float add(int n1 , float n2){
        return n2 +n1;
    }
    float add(float n1 , int n2){
        return n2 +n1;
    }
}

public class MethodOverloading {
    static void main(String[] args) {

        Addition addition = new Addition();
        System.out.println(addition.add(12,23));
        System.out.println(addition.add(1,3,8));
        System.out.println(addition.add(12.5f,8.3f));
        System.out.println(addition.add(8,8,8.3));
        System.out.println(addition.add(8.3f,7));
        System.out.println(addition.add(8,8.4f));

    }
}
