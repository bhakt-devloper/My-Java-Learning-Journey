package OOPS;

import java.util.Scanner;

class encapsulation {
    private int age ;
    private String name;
    private double per;
    public void setstudent(int a ,String b,double c)
    {
        if(age>=18&&age<=50){
            age = a;
        }else{
            System.out.println("Invalid age");
        }
        name=b;
        per=c;
    }
    public void show()
    {
        System.out.println("age= "+age);
        System.out.println("name= "+name);
        System.out.println("per= "+per);
    }

     static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter your age");
        int a=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your name");
        String b=sc.nextLine();
        System.out.println("Enter your per");
        double c=sc.nextDouble();
         encapsulation obj = new encapsulation();
         obj.setstudent(a,b,c);
         obj.show();
     }
}
