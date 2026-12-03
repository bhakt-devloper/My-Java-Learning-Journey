package Practice;

import java.util.Arrays;

public class main {
    static public String reversWords(String s) {
        System.out.println(s);
        String[] str = s.trim().split("\\s+");
        int i=0;
        int j=str.length-1;
        while(i<j){
            String temp = str[i];
            str[i]=str[j];
            str[j]=temp;
            i++;
            j--;
        }
        System.out.println(Arrays.toString(str));
        return String.join(" ", str);
    }

    static void main(String[] args) {
        String  ans =reversWords("you love i");
        System.out.println(ans);
    }
}
