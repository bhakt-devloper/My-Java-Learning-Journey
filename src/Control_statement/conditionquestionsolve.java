package Control_statement;

import java.util.Scanner;

public class conditionquestionsolve {
    static void main() {
        //Take input a lowercase character and print its uppercase version
        Scanner sc = new Scanner(System.in);
//        char lowercase;
//        System.out.println("please enter small letter: ");
//        lowercase = sc.next().charAt(0);
//        if(lowercase>='a'){
//            System.out.println("capital letter is: " + ((char)(lowercase-32)));
//
//        }else{
//            System.out.println("not identifier");
//        }
//
//        //take input a uppercase character and print its lowercase version
//        char uppercase;
//        System.out.println("please enter capital letter: ");
//        uppercase = sc.next().charAt(0);
//        if(uppercase<'a'){
//            System.out.println("capital letter is: " + ((char)(uppercase+32)));
//
//        }else{
//            System.out.println("not identifier");
//        }
//
        //take input name and print uppercase
        String name;
        System.out.println("enter your name to print uppercase: ");
        name = sc.next();
        String uppername = "";
        for(int i=0; i<name.length();i++){
            char ch = name.charAt(i);
            uppername=uppername + (char)(ch-32);
        }
        System.out.println("uppercase is: " + (uppername));

//        //take input sentence to print uppercase
//        System.out.println("enter sentance to print uppercase: ");
//        String sentence = sc.nextLine();
//        String upper = "";
//
//        for(int i = 0; i < sentence.length(); i++) {
//            char ch = sentence.charAt(i);
//
//            if(ch >= 'a' && ch <= 'z') {
//                upper = upper + (char)(ch - 32);
//            } else {
//                upper = upper + ch;   // space ya dusre characters
//            }
//        }
//        System.out.println("your uppercase is: " + upper);
//
        //take input user age and he is eligibal to vote or not vote
//        int age;
//        System.out.println("enter your age: ");
//        age = sc.nextInt();
//        if(age>=18){
//            System.out.println("you eligibal to vote: ");
//        }else{
//            System.out.println("you are note eligible");
//        }

        //take input 5 subject marks and calculate overall percentage
//        int a1,a2,a3,a4,a5;
//        System.out.println("enter subject marks: ");
//        a1 = sc.nextInt();
//        a2 = sc.nextInt();
//        a3 = sc.nextInt();
//        a4 = sc.nextInt();
//        a5 = sc.nextInt();
//        double per = ((a1+a2+a3+a4+a5)*100.0)/500;
//        System.out.println("your percentage is: " + per);
//
        //take input 5 subject marks and drop least one subject marks calculate percent drop low marks
        int sub1,sub2,sub3,sub4,sub5,min;
        System.out.println("enter subject marks: ");
        sub1 = sc.nextInt();
        sub2 = sc.nextInt();
        sub3 = sc.nextInt();
        sub4 = sc.nextInt();
        sub5 = sc.nextInt();
        min = sub1;
        if(sub2<min){
            min=sub2;
        }
        if(sub3<min){
            min=sub3;
        }
        if(sub4<min){
            min=sub4;
        }
        if(sub5<min){
            min=sub5;
        }else{
            System.out.println("please select correct marks: ");
        }
        double total = (sub1+sub2+sub3+sub4+sub5)-min;
        System.out.println("your percentage = " + (double)(total*100)/400);
    }
}
