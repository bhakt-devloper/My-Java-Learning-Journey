package OOPS;

public class argument {
    // a and b is formal argument ya parameter
    public void add(int a, int b){
        int c=a+b;
        System.out.println("sum = "+c);
    }

    static void main(String[] args) {
        argument obj = new argument();
        //1 and 2 is actual argument/argument
        obj.add(1,2);
        //java is only one type of argument is passing it is call by value
        int x=10,y=20;
        System.out.println("before increament");
        System.out.println("x:"+x+" y:"+y);
        increment(x,y);
        System.out.println("after increament");
        System.out.println("x:"+x+" y:"+y);
        //output is no change because java is only support call by value no support for call by referance

    }
    public static void increment(int x,int y){
        x=x+1;
        y=y+1;
    }
}
