package Method;

public class Methods_functions {
    //void type
    //zero return type function
    //no parameters function/method
    static void print2katable() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(2 * i);
        }
    }
    //void type
    //zero return type function
    //parameters function
    static void sum(int x, int y){
        System.out.println(x + y);
    }
    //non void type
    static int add(int a, int b){
        int sum = a + b;
        return sum;
    }
    static int add(int a, int b, int c){
        int sum = a + b + c;
        return sum;
    }
    static boolean add(int a, int b, int c, int d){
        int sum = a + b + c + d;
        return sum == 30;
    }
    static void maintype(int x){
        int ans = x;
        System.out.println(ans);
        int ans2=add(1,2,3);
    }
    static void main(String[] args) {
        System.out.println("hi");
        System.out.println("hello");
        maintype(5);
        print2katable();//call no parameter function
        sum(9,2);//call parameter function
        int a=add(1,2,3);
        int b=add(1,2);
        System.out.println(a+b);
        boolean result= add(4,4,4,8);
        System.out.println(result);

    }
}
