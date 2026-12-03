package String;

public class Common_methods {
    public static void main(String[] args) {
        //.isEmpty()
        String str="";
        String str2=" ";
        String str3="b";
        System.out.println(str.isEmpty());
        System.out.println(str2.isEmpty());
        System.out.println(str3.isEmpty());

        //.isBlank()
        String str4="";
        String str5="   ";
        String str6="b";
        System.out.println(str4.isBlank());
        System.out.println(str5.isBlank());
        System.out.println(str6.isBlank());

        //.trim()
        String str7="   name ";
        System.out.println(str7.length());
        str7 = str7.trim();
        System.out.println(str7.length());

        //toUpperCase
        String str8="Name";
        String str9="my age is 18";
        System.out.println(str8.toUpperCase());
        System.out.println(str9.toUpperCase());

        //toLowerCase
        String str10="My Name Is Vatsal";
        String str11="MY NAME IS VATSAL";
        System.out.println(str10.toLowerCase());
        System.out.println(str11.toLowerCase());

        //substring()
        String str12="My Name Is Vatsal";
        System.out.println(str12.substring(3,7));
        System.out.println(str12.substring(0,7));

        //.contains()
        String str13="My Name Is Vatsal";
        String str14="My Name Is Vatsal";
        System.out.println(str13.contains("Name"));
        System.out.println(str14.contains("NAME"));
        System.out.println(str13.contains("My Name is"));
        System.out.println(str14.contains("Vatsal"));

        //.valueof()
        int num = 2345;
        String convert = String.valueOf(num);
        System.out.println(num + 1);
        System.out.println(convert + 1);

        //.startsWith()or.endsWith()
        String name = "MY name is";
        System.out.println(name.startsWith("MY"));
        System.out.println(name.startsWith("NAME"));
        System.out.println(name.startsWith("MY na"));
        System.out.println(name.endsWith("MY na"));
        System.out.println(name.endsWith("is"));
        System.out.println(name.endsWith("e is"));

        //.toCharArray()
        String name1 = "MY name is";
        char[] crr = name1.toCharArray();
        for(char cr : crr){
            System.out.println(cr);
        }

        //.split()
        String name2 = "MY, name, is, Bhaktvatsal";
        String []words = name2.split(", ");
        for(String word : words){
            System.out.println(word);
        }

        //.replace()
        String name3 = "WWW.COM";
        System.out.println(name3.replace('W','X'));
    }
}
