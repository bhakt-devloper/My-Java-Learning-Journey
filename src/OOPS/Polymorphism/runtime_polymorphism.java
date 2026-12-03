package OOPS.Polymorphism;
class langauge{
    public void gretings(){
    }
}
class hindi extends langauge{
    public void gretings(){
        System.out.println("Shuprabhat");
    }
}
class english extends langauge{
    public void gretings(){
        System.out.println("Good morning");
    }
}
class french extends langauge{
    public void gretings(){
        System.out.println("Bon Jour");
    }
}
public class runtime_polymorphism {
    public static void main(String[] args) {
        langauge L;
        L = new hindi();
        L.gretings();
        L = new english();
        L.gretings();
        L = new french();
        L.gretings();
    }
}
