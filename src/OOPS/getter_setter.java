package OOPS;

import java.util.Scanner;

public class getter_setter {
    private int age;
    private String name;
    public void setAge(int a){
        if(a>=18) {
            age = a;
        }else{
            System.out.println("error");
        }
    }
    public void setName(String b){
        name=b;
    }
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter age");
        int x = sc.nextInt();
        System.out.println("enter name");
        String y = sc.next();
        getter_setter ob = new getter_setter();
        ob.setAge(x);
        ob.setName(y);
        System.out.println("age:" + ob.getAge());
        System.out.println("name:" + ob.getName());
    }
}