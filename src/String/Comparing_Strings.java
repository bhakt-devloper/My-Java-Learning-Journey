package String;

public class Comparing_Strings {
    public static void main(String[] args) {
        //comparing = =
        String name = "Bhaktvatsal";
        String str = "Bhaktvatsal";
        if (str == name) {
            System.out.println("String value is true");
        } else {
            System.out.println("String value is false");
        }

        //comparing .equal
        String str1 = "Bhaktvatsal";
        String str2 = "Bhaktvatsal";
        if (str1.equals(str2)) {
            System.out.println("String value is equal");
        } else {
            System.out.println("String value is not equal");
        }
        String str3 = "Bhaktvatsal";
        String str4 = "BHAKTVATSAL";
        if (str3.equals(str4)) {
            System.out.println("String value is equal");
        } else {
            System.out.println("String value is not equal");
        }

        //comparing .equalIgnoreCase()
        String str5 = "Bhaktvatsal";
        String str6 = "Bhaktvatsal";
        if(str5.equalsIgnoreCase(str6)) {
            System.out.println("String value is equal");
        }else {
            System.out.println("String value is not equal");
        }
        String str7 = "Bhaktvatsal";
        String str8 = "BHAKTVATSAL";
        if(str7.equalsIgnoreCase(str8)) {
            System.out.println("String value is equal");
        }else{
            System.out.println("String value is not equal");
        }
    }
}
