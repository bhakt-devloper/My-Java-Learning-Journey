package Bitwise_operator;

public class main {
    static void main() {
        //Bitwise AND(&) Operator
        System.out.println("Bitwise AND(&) Operator");
        System.out.println(5&6);//ye kya kartha hai agar dono true honge tho true dega varna false
        System.out.println(3&2);
        System.out.println(2&1);

        //Bitwise OR(|) Operator
        System.out.println("Bitwise OR(|) Operator");
        System.out.println(5|6);//ye kya kartha hai ki agar ek bhi true hogi tho true dega varna false
        System.out.println(3|2);
        System.out.println(2|1);

        //Bitwise XOR(^) Operator
        System.out.println("Bitwise XOR(^) Operator");
        System.out.println(5^6);//ye kya karega ki agar dono value same hogi tho zero dega varna one dega
        System.out.println(3^2);
        System.out.println(2^1);

        //Bitwise NOT(~) Operator
        System.out.println("Bitwise NOT(~) Operator");
        System.out.println(~5);
        System.out.println(~3);
        System.out.println(~7);
        System.out.println(~6);

        //Bitwise Left Shift(<<) Operator
        System.out.println("Bitwise Left Shift(<<) Operator");
        System.out.println(5<<1);//ye basically jo bhi number ko jitne se left shift kar rahe use number mei 2 ka multiply kar detha hai agar 2 se left shift karenge tho 2 ki power 2 se multiply karega
        System.out.println(3<<1);
        System.out.println(2<<1);
        System.out.println(5<<2);
        System.out.println(3<<2);
        System.out.println(6<<2);
//        int n=0;
//        for(int i=1;i<=32;i++){
//            n=n+i;
//            System.out.println(n<<i);
//        }

        //Bitwise Right Shift(>>) Operator
        System.out.println("Bitwise Right Shift(>>) Operator");
        System.out.println(5>>1);//ye basically number ko 2 ki power jitne se right sift karte hai utne se divide hota hai
        System.out.println(3>>1);
        System.out.println(2>>1);
        System.out.println(5>>2);
        System.out.println(3>>2);
        System.out.println(6>>2);
    }
}
