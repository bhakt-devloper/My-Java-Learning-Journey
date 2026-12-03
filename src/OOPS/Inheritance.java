package OOPS;
//parent class
class vehical{
    public void start(){
        System.out.println("starting....");
    }
    public void accelerate(){
        System.out.println("accelerating......");
    }
    public void lefttern(){
        System.out.println("lefttern.....");
    }
    public void righttern(){
        System.out.println("righttern.....");
    }
    public void stop(){
        System.out.println("stoping....");
    }
}
//child class
class car extends vehical {
    public void reverse() {
        System.out.println("car reverse.....");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        car obj = new car();
        obj.start();
        obj.accelerate();
        obj.reverse();
        obj.lefttern();
        obj.righttern();
        obj.stop();
    }
}
