package OOPS.Polymorphism;
class calculate{
    public void area(double a){
        System.out.println("area of circle is");
        System.out.println(Math.PI*a*a);
    }
    public void area(int len,int bre){
        System.out.println("area of rectangle is");
        System.out.println(len*bre);
    }
    public void area(int side){
        System.out.println("area of square is");
        System.out.println(side*side);
    }
}

//compile polymorphism ya static polymorphism
public class compile_polymorphism {
    static void main(String[] args) {
        calculate obj=new calculate();
        obj.area(5);
        obj.area(2.5);
        obj.area(2,6);
        obj.area('A');
    }
}
