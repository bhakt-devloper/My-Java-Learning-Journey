package Control_statement;

import java.util.Scanner;

public class conditions {
    static void main() {
        Scanner sc = new Scanner(System.in);
        //if condition
//        int ag = 18;
//        if (ag >= 18) {
//            System.out.println("you can eligible to vote");
//        }
//
//        //if else
//        int age = 12;
//        if(age >= 18){
//            System.out.println("you can eligible to vote");
//        }else{
//            System.out.println("you cannot vote");
//        }

        //teranary
//        int a= 5,b=10;
//        int c =(a>=b)? a:b;
//        System.out.println(c);

        //if else-if else
//        System.out.println("enter your marks: ");
//        int d = sc.nextInt();
//        if(d>=90){
//            System.out.println("Grade A");
//        }
//        else if(d>=80){
//            System.out.println("Grade B");
//        }
//        else if(d>=70){
//            System.out.println("Grade C");
//        }
//        else if(d>=60){
//            System.out.println("Grade D");
//        }
//        else if(d>=40){
//            System.out.println("Grade E");
//        }
//        else{
//            System.out.println("Fail");
//        }

        //Nested if-else
//        System.out.println("enter your first letter gender: ");
//        char e = sc.next().charAt(0);
//        System.out.println("enter your age: ");
//        int f = sc.nextInt();
//        if(e == 'M'){
//            if(f>=18){
//                System.out.println("you can vote");
//            }
//            else{
//                System.out.println("you cannot vote");
//            }
//        }else if(e=='F'){
//                if(f>=18){
//                    System.out.println("you can vote");
//                }else {
//                    System.out.println("you cannot vote");
//                }
//        }else{
//            System.out.println("choose write gender");
//        }

        //switch case
        long x,y;
        System.out.println("choose first number: ");
         x = sc.nextLong();
        System.out.println("choose operater: ");
        char op = sc.next().charAt(0);
        System.out.println("choose second number: ");
         y = sc.nextLong();
        switch (op){
            case '+':
                System.out.println(x+y);
                break;
            case '-':
                System.out.println(x-y);
                break;
            case '/':
                System.out.println((float)x/y);
                break;
            case '*':
                System.out.println(x*y);
                break;
            default:
                System.out.println("wrong operator");
        }

    }
}
