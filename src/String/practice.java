package String;

import java.util.Scanner;

public class practice {
    static String printchar(String str){
        int n = str.length();
        for(int i=0;i<n;i++){
            char ch = str.charAt(i);
            System.out.println(ch);
        }
        return str;
    }

    static int printlength(String str){
        char ch[] = str.toCharArray();
        int n = ch.length;
        return n;
    }

    static int count(String str){
        int n = str.length();
        int count = 0;
        for(int i=0;i<n;i++){
            char ch = str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                count++;
            }
        }
        return count;
    }

    static String reverse(String str){
        int n = str.length();
        String reverse = "";
        for(int i=n-1;i>=0;i--){
            char ch = str.charAt(i);
            reverse = reverse + ch;
        }
        return reverse;
    }

    static String palindrome(String str){
        int n = str.length();
        String palindrome = "";
        for(int i=n-1;i>=0;i--){
            char ch = str.charAt(i);
            palindrome = palindrome + ch;
        }
        if(palindrome.equalsIgnoreCase(str)){
            System.out.println("palindrome");
        }else{
            System.out.println("not palindrome");
        }
        return palindrome;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //print each character of the string
        String str = "WWW.COM";
        printchar(str);

        //count length of String without length()
        int  crr = printlength("Name");
        System.out.println(crr);

        //Count vowels in a string
        int crr1 = count("LOVE");
        System.out.println(crr1);

        //Reverse a string
        String str1 = reverse("WWW.COM");
        System.out.println(str1);

        //check a string is palindrom or not
        String brr=sc.nextLine();
        String brr1 = palindrome(brr);
        System.out.println(brr1);
    }
}
