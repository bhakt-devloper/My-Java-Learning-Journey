package OOPS.Final_Keyword;
class areaofcircal{
    private int rad;
    private final double pi=3.14;
    public areaofcircal(int rad){
        this.rad=rad;
    }
    public void showarea(){
        System.out.println("Area of circular: "+pi*(rad*rad));
    }
}

public class final_Variable {
    public static void main(String[] args) {
        areaofcircal a=new areaofcircal(5);
        a.showarea();
    }
}
