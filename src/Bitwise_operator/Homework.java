package Bitwise_operator;

import java.util.Scanner;

public class Homework {
    static void main(String[] args) {
        //find missing number in array using xor(only one missing number is find)
//        int arr[] ={2,3,4,5,6};
//        int xor1=0;
//        int xor2=0;
//        for(int i=0;i<arr.length;i++){
//            xor1=xor1^arr[i];
//        }
//        for(int i=1;i<=arr[arr.length-1];i++){
//            xor2=xor2^i;
//        }
//        System.out.println(xor1^xor2);
//
//        //two missing number using xor
//        System.out.println("two missing number is");
//        int brr[] ={2,3,5,6};
//        int x=0;
//        int y=0;
//        for(int i=0;i<brr.length;i++){
//            x=x^brr[i];
//        }
//        for(int i=1;i<=brr[brr.length-1];i++){
//            y=y^i;
//        }
//        int xor= x^y;
//        xor=(xor&(-xor));
//        int a=0;
//        int b=0;
//        for(int i=1;i<=brr[brr.length-1];i++){
//            if((i&xor)==0){
//                a=a^i;
//            }
//            else{
//                b=b^i;
//            }
//        }
//        int p=0;
//        int q=0;
//        for(int i=0;i<brr.length;i++){
//            if((brr[i]&xor)==0){
//                p=p^brr[i];
//            }
//            else{
//                q=q^brr[i];
//            }
//        }
//        System.out.println(a^p);
//        System.out.println(b^q);
//
        //find two unique element (Other appear twice)
//        System.out.println("two unique element is");
//        int uq[]={3,3,4,5,45,4,6,7,6,7};
//        int f=0;
//        for(int i=0;i<uq.length;i++){
//            f=f^uq[i];
//        }
//        int s=(f&(-f));
//        int d=0;
//        int e=0;
//        for(int j=0;j<uq.length;j++){
//            if((uq[j]&s)==0){
//                d=d^uq[j];
//            }
//            else {
//                e=e^uq[j];
//            }
//        }
//        System.out.println(d);
//        System.out.println(e);

        //check if number is power of 4
        Scanner sc=new Scanner(System.in);
//        System.out.println("enter a number");
//        int n=sc.nextInt();
//        int count =0;
//        if((n&(n-1))==0){
//            while(n!=0) {
//                if ((n >> 1) != 0) {
//                    count++;
//                }
//                n = n >> 1;
//            }
//            if((count&1)==0){
//                System.out.println("number is power of 4");
//            }
//            else{
//                System.out.println("number is not power of 4");
//            }
//        }
//        else{
//            System.out.println("number is not power of 4");
//        }

        //convert decimal to binary manually
//        System.out.println("enter a number");
//        String store="";
//        int num =sc.nextInt();
//        while(num!=0){
//            int digit=num&1;
//            store+=digit;
//            num=num>>1;
//        }
//        for(int i=store.length()-1;i>=0;i--){
//            char ch=store.charAt(i);
//            System.out.print(ch);
//        }

        //Implement fast exponentiation using bitwise
        System.out.println("enter Number");
        int b=sc.nextInt();
        System.out.println("enter power of a Number");
        int p=sc.nextInt();
        int ans=1;
        while(p!=0){
            if((p&1)==1){
                ans=ans*b;
            }
            b=b*b;
            p=p>>1;
        }
        System.out.println("Answer= "+ ans);
    }
}
