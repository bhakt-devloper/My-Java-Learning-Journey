package OOPS.Binding;
class pop{
    public void show(){
        System.out.println("Good morning this is pop class show");
    }
}
class sop extends pop{
    public void show(){
        System.out.println("Good morning this is sop class show");
    }
}

public class late_Binding {
    public static void main(String[] args) {
        //the output will be provide in sop class method because late binding is only focus of obj
        pop p;
        p  = new sop();
        p.show();
    }
}
