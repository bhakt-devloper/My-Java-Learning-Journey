package OOPS;

public class statickeyword {
    //static classes
    int a;
    static int b;
    public static void main(String[] args) {
        statickeyword obj = new statickeyword();
        statickeyword obj2 = new statickeyword();
        statickeyword obj3 = new statickeyword();
        obj.a=10;
        obj.b=20;
        obj3.a=30;
        System.out.println("obj.a:"+obj.a+" obj.b:"+obj.b+" obj3.a:"+obj3.a);
        statickeyword.b=10;
        statickeyword.b=20;
        statickeyword.b=30;
        System.out.println("staticDemo.b:"+ statickeyword.b+" staticDemo.b:"+ statickeyword.b+" staticDemo.b:"+ statickeyword.b);

    }
}
