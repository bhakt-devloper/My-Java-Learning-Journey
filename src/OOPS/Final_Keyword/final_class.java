package OOPS.Final_Keyword;
final class a{
    public void name(){
        System.out.println("My name is Bhaktvatsal Patidar");
    }
}
//does not inheritance of parent class because parent class is final
//class b extends a{
   // public void name(){
     //   System.out.println("My name is Bhaktvatsal Patidar");
   // }
//}
public class final_class {
    static void main(String[] args) {
        a obj=new a();
        obj.name();
    }
}
