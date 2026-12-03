package OOPS;

public class Methodoverloading {
    //change by data type
    public int add(int a, int b) {
        return a + b;
    }
    public double add(double a, double b) {
        return a + b;
    }
    public String add(String a, String b) {
        return a + b;
    }
    //change by number of parameter
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    public int add(int a, int b, int c, int d) {
        return a + b + c + d;
    }
    //change by order of parameter
    public void order(int a , String b){
        System.out.println("int a = " + a + "String b = " + b);
    }
    public void order(String a , int b){
        System.out.println("String a = " + a + "int b = " + b);
    }

    static void main() {
        Methodoverloading ob = new Methodoverloading();
        System.out.println(ob.add(1,2));
        System.out.println(ob.add("good","morning"));
        System.out.println(ob.add(1.12,2.3));
        System.out.println(ob.add(1,2,3,4));
        System.out.println(ob.add(1,2,3));
        ob.order(12,"my");
        ob.order("why",13);
    }
}
