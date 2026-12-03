package OOPS;
//use this keyword
 class student{
    private int roll;
    private String name;
    private double per;
    public student(int roll,String name,double per){
        this.roll=roll;
        this.name=name;
        this.per=per;
    }
    public void getstudent(){
        System.out.println("roll="+roll);
        System.out.println("name="+name);
        System.out.println("per="+per);
     }
}
//use this keyword for constructor chaining
class area{
     private int length;
     private int  width;
     private int height;
     private static int area;
     public area(int length,int width,int height){
         this.length=length;
         this.width=width;
         this.height=height;
     }
     public area(int volume) {
         this(volume, volume, volume);
     }
     public area(){
         this(1,1,1);
     }
     public void getarea(){
         area = length*width*height;
         System.out.println("area="+area);
     }
}
public class thisKeyword {
     static class usestudent {
         public static void main(String[] args) {
             student a=new student(1,"ankit",80);
             student b=new student(2,"bavesh",90);
             a.getstudent();
             b.getstudent();
         }
     }
     static class usearea {
         public static void main(String[] args) {
             area a=new area(20,10,10);
             area b= new area(20);
             area c=new area();
             a.getarea();
             b.getarea();
             c.getarea();
         }
     }
}
