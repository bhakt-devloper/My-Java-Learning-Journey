package OOPS;

import java.util.Scanner;

public class staticBlock {
    private int id;
    private String name;
    private int balance;
    private static double rateofInterest;
    public staticBlock(int a, String n, int b) {
        id = a;
        name = n;
        balance = b;
    }
    public void show(){
        System.out.println("the id is= "+id+"\n"+"the name is= "+name+"\n"+"the balance is= "+balance+"\n"+"the rate of interest is= "+rateofInterest);
    }
    static{
        System.out.println("enter rate of interest");
        Scanner sc = new Scanner(System.in);
         rateofInterest = sc.nextDouble();
        //System.out.println("rate of interest is "+rateofInterest);
    }

    static void main(String[] args) {
        staticBlock b = new staticBlock(121,"dinesh",20000);
        b.show();
        staticBlock a = new staticBlock(123,"arpita",75000);
        a.show();
    }

}
