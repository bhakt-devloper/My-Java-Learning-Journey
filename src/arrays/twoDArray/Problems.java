package arrays.twoDArray;

import java.util.Arrays;

class Problems {
    //Print the sum of each row in a 2d Array
    static int[] sumEachRowin2d(int[][] arr) {
        int row = arr.length;
        int[] ans = new int[row];
        int col = arr[0].length;
        for (int i = 0; i < row; i++) {
            int sum = 0;
            for (int j = 0; j < col; j++) {
                sum += arr[i][j];
            }
            ans[i] = sum;
        }
        return ans;
    }

    //Wave Print A Matrix
    static void wavePrint(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        for (int i = 0; i < col; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < row; j++) {
                    System.out.print(arr[j][i] + " ");
                }
            } else {
                for (int j = row - 1; j >= 0; j--) {
                    System.out.print(arr[j][i] + " ");
                }
            }
            System.out.println();
        }
    }

    //Transpose of Matrix
    static int[][] transpose(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        int[][] ans = new int[col][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                ans[i][j] = arr[j][i];
            }
        }
        return ans;
    }

    //rotate matrix
    static int[][] rotate(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        for (int i = 0; i < row; i++) {
            for (int j = i; j < col; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
            int a = 0;
            int b = col - 1;
            while (a < b) {
                int temp = arr[i][a];
                arr[i][a] = arr[i][b];
                arr[i][b] = temp;
                a++;
                b--;
            }
        }
        return arr;
    }

    //Spiral print A Matrix
    static void spiralPrint(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        int startrow = 0;
        int endrow = n - 1;
        int startcol = 0;
        int endcol = m - 1;
        while (startrow <= endrow && startcol <= endcol) {
            //print top row
            for (int i = startcol; i <= endcol; i++) {
                System.out.print(arr[startrow][i] + ", ");
            }
            startrow++;
            //print right col
            for (int i = startrow; i <= endrow; i++) {
                System.out.print(arr[i][endcol] + ", ");
            }
            endcol--;
            //print bottom row
            if (startrow <= endrow) {
                for (int i = endcol; i >= startcol; i--) {
                    System.out.print(arr[endrow][i] + ", ");
                }
                endrow--;
            }
            //print left col
            if (startcol <= endcol) {
                for (int i = endrow; i >= startrow; i--) {
                    System.out.print(arr[i][startcol] + ", ");
                }
                startcol++;
            }
        }
    }

    static void main(String[] args) {
        //Print the sum of each row in a 2d Array
//        int[][] arr={{10,20,30},{20,5,5},{10,20,5}};
//        int ans[]=sumEachRowin2d(arr);
//        System.out.println(ans[0]+" "+ans[1]+" "+ans[2]);

        //Wave Print A Matrix
//        int[][] arr={{1,5,9,13},{2,6,10,14},{3,7,11,15},{4,8,12,16}};
//        wavePrint(arr);

        //Transpose of Matrix
//        int[][] arr={{1,5,9,13},{2,6,10,14},{3,7,11,15},{4,8,12,16}};
//        int[][] ans=transpose(arr);
//        for(int[] row :ans) {
//            for (int i : row) {
//                System.out.print(i + "  ");
//            }
//            System.out.println();
//        }

        //Spiral print A Matrix
//        int[][] arr={{1,2,3,4,5,6},{7,8,9,10,11,12},{13,14,15,16,17,18},{19,20,21,22,23,24},{25,26,27,28,29,30},{31,32,33,34,35,36}};
//        int arr[][]={{1,2,3,4,5}};
//        spiralPrint(arr);

        //rotate matrix
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] ans = rotate(arr);
        for (int[] row : ans) {
            for (int i : row) {
                System.out.print(i + "  ");
            }
            System.out.println();
        }
    }
}