package OOPsRevision;


public class MethodOverloading2 {
    static void main(String[] args) {
        int [] a = {2,3,6,8};
        System.out.println("Main method with String[] args");
        main(a);
        main(2,6);
    }
    static void main(int n1 , int n2) {
        System.out.println("Main method with n1 and n2");
    }
    static void main(int[] args) {
        System.out.println("Main method with int[] args");
    }

}
