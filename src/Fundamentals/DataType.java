package Fundamentals;

public class DataType {
    static void main(String[] args) {
        byte num1  = 127; // use 1 byte  , range -128 to 127
        short num2 = 5456; // use 2 bytes , range 32768 to 32767
        int num3 = 123; // use 4 bytes ,
        long num4 = 122333222222222L; // use 8 bytes

        // default data type of any whole number in java is int
        int age = 18;
        System.out.println("age"); // age
        System.out.println(age); // 18

        System.out.println("**************************************************************");


        byte n1 = 45;
        byte n2 = 56;

//      byte result = n1+n2;// whenever we perform operation on whole number result in int data type..
        int result = n1+n2;

//        char c = "d"; invalid
//        char d = 'cc'; invalid
        char c = 's'; // valid, use 2 bytes

        // boolean => true / false don't know how many byte it take
        boolean yes = true;
        boolean no = false;

        // real number = > 81.56

        float a = 56.79f;
        double b = 123.79999098;
        // by default data type in real number is Doublec


    }
}
