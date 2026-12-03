package basics_in_java;

public class data_type {
    static void main() {
        byte age = 1;
        System.out.println(age);//stor 1 byte of data

        int value = 234;
        System.out.println(value);//store 4  byte of data

        long sum = 27773;
        System.out.println(sum);// store 8 byte  of data

        float sub = 0.29f;
        System.out.println(sub);//store 4 byte of data

        double a = 33.38399;
        System.out.println(a);//store 8 byte of data

        short b = 23;
        System.out.println(b);//store 2 byte of data

        boolean c = true;
        System.out.println(c);// store 1 byte of data

        char d = 'a';
        System.out.println(d);// store 2 byte of data
        System.out.println((d+2));
        System.out.println("the char value is: " + (char)(d+2));

        //datatype explicit conversion or type casting
        long big = 123456789;
       // int show = big;//it is not store in big data
       // System.out.println(show);
        int show = (int)big;
        System.out.println(show);//this is type casting big value is stored but very big value is not stored
    }
}
