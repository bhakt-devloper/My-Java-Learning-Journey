package String;

import java.util.Scanner;

public class String_input {
    static void main(String[] args) {
        //nextLine() input
        String str;
        Scanner sc = new Scanner(System.in);
        str = sc.nextLine();
        System.out.println("String value is " + str);

        //next() input
        String str2 = sc.next();
        System.out.println("String value is " + str2);
    }
}
