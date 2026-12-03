package OOPS.Polymorphism;

abstract class instrument{
    abstract public void sound();
}
class dholak extends instrument {
    @Override
    public void sound() {
        System.out.println("Dholak sound");
    }
}
class tabla extends instrument {
    @Override
    public void sound() {
        System.out.println("Tabla sound");
    }
}
class gitar extends instrument {
    @Override
    public void sound() {
        System.out.println("Gitar sound");
    }
}
public class abstract_keyword {
    public static void main(String[] args) {
        instrument p;
        p=new dholak();
        p.sound();
        p=new tabla();
        p.sound();
        p=new gitar();
    }
}
