package String;

import java.util.Scanner;

public class homework {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Count consonants in a string
//        System.out.println("enter a string");
//        String str1 = sc.nextLine();
//        int count = 0;
//        for(int i=0;i<str1.length();i++){
//            char ch = str1.charAt(i);
//            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='I'||ch=='O'||ch=='U'||ch=='A'||ch=='E'){
//                continue;
//            }else{
//                count++;
//            }
//        }
//        System.out.println("consonants in a string is= "+ count);
//
        //convert string to uppercase without using method
//        System.out.println("enter a string");
//        String str2 = sc.nextLine();
//        String uppercase="";
//        for(int i=0;i<str2.length();i++){
//            char ch = str2.charAt(i);
//            if(ch>='a' && ch<='z'){
//                uppercase+=(char)(ch-32);
//            }else{
//                uppercase+=ch;
//            }
//        }
//        System.out.println("uppercase of a string is: "+uppercase);

        //find frequency of a character
//        System.out.println("enter the name of a string");
//        String crr = sc.nextLine();
//        int count=0;
//        System.out.println("enter the char to find frequency");
//        char ch = sc.next().charAt(0);
//        for(int i=0;i<crr.length();i++){
//            char ch1 = crr.charAt(i);
//                if(ch==(char)(ch1-32)||ch==(char)(ch1+32)||ch==ch1) {
//                    count++;
//            }
//        }
//        System.out.println(count);

        //remove all spaces from string
//        System.out.println("enter the name of a string");
//        String crr2 = sc.nextLine();
//        String chr = "";
//        for(int i=0;i<crr2.length();i++){
//            char chr1 = crr2.charAt(i);
//            if(chr1 == ' '){
//                continue;
//            }
//            chr+=chr1;
//        }
//        System.out.println(chr);

        //check if string contains only digits
//        System.out.println("enter string");
//        String str1 = sc.nextLine();
//        boolean isdigit = true;
//        for(int j=0;j<str1.length();j++){
//               if(!(str1.charAt(j)>='0'&&str1.charAt(j)<='9')){
//                   isdigit = false;
//                   break;
//            }
//        }
//        System.out.println(isdigit);

        //count words in sentence
        System.out.println("enter sentance");
        String str2 = sc.nextLine();
        int count = 0;
        for(int j=0;j<str2.length();j++){
            if(str2.charAt(j)==' '&&str2.charAt(j-1)!=' '){
                count++;
            }
        }
        System.out.println(count+1 );
    }
}
