package OOPS;

public class constructor {
    private int age;
    private String name;
    public constructor(int x,String y){
        if(x>=18){
            age=x;
        }else{
            System.out.println("error");
        }
        name=y;
    }
    public void showdetail(){
        System.out.println("age:"+age);
        System.out.println("name:"+name);
    }

    static void main(String[] args) {
        constructor ob=new constructor(17,"mohan");
        ob.showdetail();
    }
}
