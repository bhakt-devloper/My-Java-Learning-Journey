package OOPS.Final_Keyword;
class bike{
    public final void speed(){
        System.out.println("bike speed at 150kph");
    }
}
class honda extends bike{
    //do not use method overriding because parent class methoid is final
   // public  void speed(){
      //  System.out.println("honda speed at 200kph");
    //}

}
public class final_methods {
    static void main(String[] args) {
        honda h=new honda();
        h.speed();
    }
}
