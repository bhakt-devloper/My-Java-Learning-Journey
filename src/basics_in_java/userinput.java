package basics_in_java;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Scanner;

public class userinput {
    static void main() {
        int firstnum,secondnum;
        Scanner sc = new Scanner(System.in);
        System.out.println("choose firstnum: ");
         firstnum = sc.nextInt();
        System.out.println("choose secondnum: ");
         secondnum = sc.nextInt();
        System.out.println("Answer is = " + (firstnum + secondnum));
        System.out.println("choose float value: ");
        float a = sc.nextFloat();
        System.out.println("choose boolean value: ");
        boolean b = sc.nextBoolean();
        System.out.println("choose Biginteger value: ");
        BigInteger c = sc.nextBigInteger();
        System.out.println("choose BigDecimal value: ");
        BigDecimal d = sc.nextBigDecimal();
        System.out.println((a/2) + "\n" +(!b) + "\n" + (c) + "\n" + (d));
        sc.close();


    }
}
