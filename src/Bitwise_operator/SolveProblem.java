package Bitwise_operator;

import java.util.Scanner;

public class SolveProblem {
    static void main(String[] args) {
        //check number even or odd
        System.out.println("Enter number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if((n&1)==0) {
            System.out.println("Number is even");
        }
        else{
            System.out.println("Number is odd");
        }

        //check power of 2
        System.out.println("Enter number");
        int m = sc.nextInt();
        if((m&(m-1))==0){
            System.out.println("Number is power of 2");
        }
        else{
            System.out.println("Number is not power of 2");
        }

        //swap two numbers
        int a=5;
        int b=9;
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("a="+a+", b="+b);

        //count number of set bit
        int num=4;
        int count=0;
        while(num!=0){
            if((num&1)!=0){
                count++;
            }
            //right shift to remove this bit
            num=num>>1;
        }
        System.out.println("Set bit count= "+count);

        //remove last set bit
        int p=10;
        System.out.println("last set bit is remove: "+(p&(p-1)));

        //get last set bit
        int q=10;
        System.out.println("get last set bit: "+(q&-(q)));
    }
}
