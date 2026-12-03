package OOPS;

public class basicrepresantation {
    int roll;
    String name;
    double per;
    static void main(String[] args) {
        //driver class
        basicrepresantation s;
        s = new basicrepresantation();//or hum direct ise ese bhi bana sakte hai. student s = new student();
        s.roll = 10;
        s.name = "John";
        s.per = 10.5;
        System.out.println("roll= "+s.roll);
        System.out.println("name= "+s.name);
        System.out.println("per= "+s.per);
    }
}

