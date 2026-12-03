package Control_statement;

import java.util.Scanner;

public class loopsquestionsolve {
    static void main(String[] args) {
        //take user input and check prime or not prime
        Scanner sc = new Scanner(System.in);
//        int n;
//         n = sc.nextInt();
//        if(n==1 || n==0){
//            System.out.println("not prime: ");
//        }
//        else if(n==2){
//            System.out.println("prime: ");
//        }
//                else {
//            for (int i = 2; i < n; i++) {
//                if (n % i == 0) {
//                    System.out.println("not prime: ");
//                    break;
//                }else{
//                    if(i>=n-1){
//                        System.out.println("not prime: ");;
//                    }
//                }
//            }
//        }
//
//        //print all prime numbers from 1 to 100
//        int count=0;
//        for(int i = 2; i <= 100; i++){
//            for(int j = 2; j <= i; j++){
//                if(i%j==0&&i!=2){
//                    break;
//                }else{
//                    if(j>=i-1){
//                        if(i==2){
//                            System.out.println(i);
//                            count++;
//                        }else {
//                            System.out.println(i);
//                            count++;
//                        }
//                    }
//                }
//            }
//        }
//        System.out.println("the prime number count 1 to 100 is: " + count);
//
        int n;
        System.out.println("enter number");
        n = sc.nextInt();
        int count=0;
        for(int i = 1; i <= n; i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("prime number" );
        }else{
            System.out.println("not prime");
        }

        //print counting from 1 to n
//        int a;
//        System.out.println("enter a number: ");
//        a = sc.nextInt();
//        for( int i = 1; i <= a; i++){
//            System.out.println( i);
//        }
//
//        //print counting from n to 1
//        int c;
//        System.out.println("enter a number: ");
//        c = sc.nextInt();
//        for( int i = c; i >= 1; i--){
//            System.out.println( i);
//        }
//
//        //print the 10 multiples of n
//        int d;
//        System.out.println("enter a number: ");
//        d = sc.nextInt();
//        for( int i = 2; i <= 10; i++){
//            System.out.println(i*d);
//        }
//
//        //print all even number from 1 10 100
//        for( int j= 2; j <= 100; j+=2){
//            System.out.println( j);
//        }
//
//        //print the sum of all the numbers from 1 to n
//        int numb , b=0;
//        System.out.println("enter a number: ");
//        numb = sc.nextInt();
//        for( int i = 1; i <= numb; i++){
//            b = b+i;
//        }
//        System.out.println(b);
//
        //print all integer i range from 50 to 100 , that are perfectly divisible by 7
//        int coun=0;
//        for( int e = 50; e <= 100; e++){
//            if(e%7==0){
//                System.out.println(e);
//                System.out.println("count is equal to: " + coun++);
//            }
//        }
    }
}
