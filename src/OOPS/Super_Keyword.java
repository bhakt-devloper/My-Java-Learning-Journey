package OOPS;
//use super keyword in constructor by parent and child class
class add{
    public add(int a,int b){
        System.out.println("by adding data= "+a+","+b);
    }
}
class sub extends add {
    public sub(){
        super(10,2);
        System.out.println("by subtracting data");
    }
}
//use super keyword in methodoverriding
class frontenddevloper{
    public void myskills(){
        System.out.println("myskills for frontend devloper i know html+css+js+react");
    }
}
class fullstackdevloper extends frontenddevloper{
    public void myskills(){
        super.myskills();
        System.out.println("myskills for bakend devloper i know node+mango+express");
    }
}


public class Super_Keyword {
    public static void main(String[] args) {
        sub a = new sub();
        fullstackdevloper b = new fullstackdevloper();
        b.myskills();
    }
}
