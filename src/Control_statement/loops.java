package Control_statement;

public class loops {
    static void main(String[] args) {

        //nested for loop
        for (int i = 1; i <= 10; i++) {
            for (int j = 2; j <= 5; j++) {
                System.out.print(j * i + "\t");
            }
            System.out.println();
        }

        //while loop
        int a = 1;
        while (a <= 10) {
            System.out.println(a);
            a++;
        }

        //nested while loop
        int c=1;
        while (c <= 10) {
            int d = 2;
            while (d <= 10) {
                System.out.print(d*c + "\t");
                d++;
            }
            System.out.println();
            c++;
        }

        //do while loop
        int b = 1;
        do {
            System.out.println(b);
            b++;
        } while (b <= 10);

        //continue and break for loop
        for (int i = 1; i <= 10; i++) {

            if(i==5){
                break;
            }
            System.out.println(i);
        }
        for (int i = 1; i <= 10; i++) {
            if(i==5){
                continue;
            }
            System.out.println(i);
        }
    }
}