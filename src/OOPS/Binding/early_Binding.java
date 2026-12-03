package OOPS.Binding;
class parent{
    public static void show(){
        System.out.println("this show in parent class");
    }
}
class child extends parent{
    public static void show(){
        System.out.println("this show in child class");
    }
}

public class early_Binding {
    public static void main(String[] args) {
        //because this is static binding is only focus of reference class so output to provide in parent class method
        parent p = new child();
        p.show();
    }
}
