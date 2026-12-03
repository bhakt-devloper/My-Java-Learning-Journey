package basicmathes;

import java.util.Scanner;

public class problem {
    //check number is palindrom or not
    static void palindrome(int n) {
        int reverse = 0;
        int num = n;
        while (n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }
        if (num == reverse) {
            System.out.println(num + " is a palindrome");
        }
        else {
            System.out.println(num + " is not a palindrome");
        }
    }

    //reverse of number
    static int reversenum(int n) {
        int reverse = 0;
        while (n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }
        return reverse;
    }

    //sum of digits of a number
    static int sumnum(int n) {
        int sum = 0;
        while (n != 0) {
            int digit = n % 10;
            sum = sum + digit;
            n = n / 10;
        }
        return sum;
    }

    //check a number is prime or not
    static void primenumber(int n) {
        boolean isprime = true;
        if (n<=1) {
            isprime = false;
        }else{
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    isprime = false;
                    break;
                }
            }
        }
        if(isprime == false){
            System.out.println(n + " is not prime number");
        }else{
            System.out.println(n + " is prime number");
        }
    }

    //find gcd of a number / hcf of a number
    static int gcdnumber(int a, int b) {
        while (a != 0) {
         int store=a;
            a=b%a;
            b=store;
        }
        return b;
    }

    //armstrong number
    static void armstrong(int n) {
        int arm = 0;
        int store = n;
        while (n != 0) {

            int digit = n % 10;
            arm = arm + digit * digit * digit;
            n = n / 10;
        }
        if (arm == store) {
            System.out.println(store + " is an armstrong number");
        } else {
            System.out.println(store + " is not an armstrong number");
        }
    }

    //perfect number
    static void perfectnumber(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                System.out.println(i + " is a divisor of "+n);
                sum = sum + i;
            }
        }
        if (sum == n) {
            System.out.println(n + " is a perfect number");
        } else {
            System.out.println(n + " is not a perfect number");
        }
    }

    //1 to n prime number
    static int prime(int n) {
        int count = 0;
        for (int i = 2; i <= n; i++) {
            boolean isprime = true;
            for (int j = 2 ; j*j <= i; j++) {
                if (i % j == 0) {
                    isprime = false;
                    break;
                }
            }
            if (isprime) {
                System.out.println(i + " is a prime number");
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //palindrom number
//        System.out.println("Enter a number:");
//        int n = sc.nextInt();
//        palindrome(n);
//
//        //reverse of number
//        System.out.println("Enter a number:");
//        int  reversed = sc.nextInt();
//        int ans = reversenum(reversed);
//        System.out.println(ans);
//
//        //sum of digits of a number
//        System.out.println("Enter a number:");
//        int num = sc.nextInt();
//        int ans1 = sumnum(num);
//        System.out.println(ans1);

        //check a number is prime or not
//        System.out.println("enter a number");
//        int ans2 = sc.nextInt();
//        primenumber(ans2);

        //gcd of a number
//        System.out.println("enter first number");
//        int a = sc.nextInt();
//        System.out.println("enter second number");
//        int b = sc.nextInt();
//        int n=gcdnumber(a,b);
//        System.out.println("The greatest common divisor is "+n);

        //lcm of 2 number using division method
//        int a=sc.nextInt();
//        int b=sc.nextInt();
//        int max = (a>b)?a:b;
//        int lcm=1;
//        for(int i=2;i<=max;i++){
//                while(a%i==0||b%i==0){
//                    if(a%i==0){
//                        a=a/i;
//                    }
//                    if(b%i==0){
//                        b=b/i;
//                    }
//                    lcm=lcm*i;
//            }
//        }
//        System.out.println(lcm);

        //find lcm using hcf
//        System.out.println("enter first and second number");
//        int n = sc.nextInt();
//        int m = sc.nextInt();
//        int result = gcdnumber(n, m);
//        int lcm = (n*m)/result;
//        System.out.println("lcm is: "+lcm);

        //armstrong
//        System.out.println("enter a three digit number");
//        int s=sc.nextInt();
//        armstrong(s);

        //perfect number
//        System.out.println("enter number to check perfect or not: ");
//        int p = sc.nextInt();
//        perfectnumber(p);

        //1 to n prime number
//        System.out.println("print 1 to enter your number prime number: ");
//        int q = sc.nextInt();
//        int ans = prime(q);
//        System.out.println("count 1 to n prime number is: "+ans);

        //
        int n = sc.nextInt();
        boolean prime[] = new boolean[n+1];
        for (int i = 2; i*i <= n; i++) {
            if (!prime[i]) {
                for (int j = i * i; j <= n; j+=i) {
                    prime[j] = true;
                }
            }
        }
        int count = 0;
        for (int i = 2; i <= n; i++) {
            if (!prime[i]) {
                System.out.println(i + " is a prime number");
                count++;
            }
        }
        System.out.println( "1 to n prime number is : " + count);

    }
}
