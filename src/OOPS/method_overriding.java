package OOPS;
class same{
    public void name(){
        System.out.println("my name is");
    }
}
class name extends same{
    public void name(){
        super.name();
        System.out.println("Bhaktvatsal patidar");
    }
}

public class method_overriding {
    public static void main(String[] args) {
        name a = new name();
        a.name();
    }
}
