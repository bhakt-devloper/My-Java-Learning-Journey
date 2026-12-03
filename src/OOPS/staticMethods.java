package OOPS;

public class staticMethods {
    private int age;
    private String name;
    public staticMethods(int a, String n) {
        age = a;
        name = n;
    }
    public static int add(int a, int b) {
        return a + b;
    }
    public void show(){
        System.out.println("age: " + age+" name: "+name);
    }

  public  static void main(String[] args) {
        staticMethods a = new staticMethods(18,"rahul");
        a.show();
        staticMethods b = new staticMethods(21,"dinesh");
        b.show();
      System.out.println("the sum= "+staticMethods.add(5,10));
    }
}
