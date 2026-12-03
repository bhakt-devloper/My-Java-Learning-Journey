package arrays;

import java.util.Scanner;

public class arrays {
    static void main(String[] args) {
        //1D array
//        //array declaration
//        int arr[];
//        //array allocation
//        int brr[] = new int[5];
//        //array initialisation
//        int nums[] = {10,20,30};

        //array elements value print index value is start from 0 to n-1
        //to calculate by for loop
//        int cal[] = {10,20,30,40,50};
//        int n= cal.length;
//        for(int i=0;i<n;i++){
//            System.out.println("arrays element value is: " + cal[i]);
//        }

        //to calculate by for each loop
//        for(int value:cal){
//            System.out.println("arrays element value is: " + value);
//        }

        //take input in array
//        int inp[] = new int[5];
        Scanner sc = new Scanner(System.in);
//        int n=inp.length;
//        for(int i=0;i<n;i++){
//            System.out.println("enter array value: " + i);
//            inp[i]=sc.nextInt();
//            System.out.println("print value: " + inp[i]);
//        }

        //2D arrays
        //declaration
        int[][] arr;
        //alocation
        arr = new int[5][5];
        //initilization

        int brr[][] = {{2, 3, 4}, {3, 4, 5}, {4, 5, 6}};
        //print element in 2d arrays
        System.out.println(brr[0][0]);//output 2
        //full array element print
        int rowlenght = brr.length;
        System.out.println("2d arrays is: ");
        for (int i = 0; i < rowlenght; i++) {
            int collength = brr[i].length;
            for (int j = 0; j < collength; j++) {

                System.out.print(brr[i][j] + "  ");
            }
            System.out.println();
        }

        //input in 2d arrays and print
        int lets[][] = new int[3][4];
        for (int i = 0; i < lets.length; i++) {
            for (int j = 0; j < lets[i].length; j++) {
                System.out.println("provide value for row= " + i + " and column= " + j);
                lets[i][j] = sc.nextInt();
            }
        }
        //print arrays
        for (int i = 0; i < lets.length; i++) {
            for (int j = 0; j < lets[i].length; j++) {
                System.out.print(lets[i][j] + "  ");
            }
            System.out.println();
        }
    }
}