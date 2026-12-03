package OOPS.Polymorphism;

interface Car{
    public void speed();
}
class bmw implements Car{
    @Override
    public void speed(){
        System.out.println("the speed of bmw is 120 km/h");
    }
}
class fortuner implements Car{
    @Override
    public void speed() {
        System.out.println("the speed of fortuner is 90 km/h");
    }
}
class alto implements Car{
    @Override
    public void speed() {
        System.out.println("the speed of alto is 60 km/h");
    }
}
public class interface_keyword {
    public static void main(String[] args) {
        Car obj;
        obj=new bmw();
        obj.speed();
        obj=new fortuner();
        obj.speed();
        obj=new alto();
        obj.speed();
    }
}
