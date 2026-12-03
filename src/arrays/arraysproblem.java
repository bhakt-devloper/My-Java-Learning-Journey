package arrays;

import java.util.Scanner;

public class arraysproblem {
    static void main(String[] args) {
        //for 1D array
        //print sum of array element
        Scanner sc=new Scanner(System.in);
//        int arr[] = new int[5];
//        int n=arr.length;
//        int sum=0;
//        for(int i=0;i<n;i++){
//            System.out.println("enter array value");
//            arr[i]=sc.nextInt();
//            sum=sum+arr[i];
//        }
//        System.out.println("the sum of array value is: " + sum);
//
        //print multiply of array element
//        int mul=1;
//        int brr[]=new int[5];
//        System.out.println("enter array value");
//        for(int i=0;i<5;i++){
//            brr[i]=sc.nextInt();
//            mul=mul*brr[i];
//        }
//        System.out.println("the mul of array value is: " + mul);
//
//        //find maximum value inside in array
//        int a[] = new int [8];
//
//        System.out.println("enter array value");
//        a[0]=sc.nextInt();
//        int max=a[0];
//        for(int i=1;i<8;i++){
//            a[i]=sc.nextInt();
//
//            if(a[i]>max){
//                max = a[i];
//            }
//        }
//        System.out.println("maximum value is " + max);
//
//        //find minimum value inside in array
//        int b[] = new int [8];
//
//        System.out.println("enter array value");
//        b[0]=sc.nextInt();
//        int min =b[0];
//        for(int i=1;i<8;i++){
//            b[i]=sc.nextInt();
//            if(b[i]<=min){
//                min = b[i];
//            }
//        }
//        System.out.println("minimum value is " + min);

        //for 2D Arrays
        //take input 2d arrays of row is 3 and col is 4 and calculate sum of the element
//        int a[][]=new int[3][4];
//        int sum = 0;
//        for(int i=0;i<a.length;i++){
//            for(int j=0;j<a[i].length;j++){
//                System.out.println("provide value for row= "+i+" and column= "+j);
//                a[i][j]=sc.nextInt();
//                sum+=a[i][j];
//            }
//        }
//        for(int i=0;i<a.length;i++){
//            for(int j=0;j<a[i].length;j++){
//                System.out.print(a[i][j]+" ");
//            }
//            System.out.println();
//        }
//        System.out.println("sum of the arrays is= "+sum);

//        //print the max element in arrays
//        int b[][]=new int[3][4];
//        for(int i=0;i<b.length;i++){
//            for(int j=0;j<b[i].length;j++){
//                System.out.println("provide value for row= "+i+" and column= "+j);
//                b[i][j]=sc.nextInt();
//
//            }
//        }
//        int  max=b[0][0];
//        for(int i=0;i<b.length;i++){
//            for(int j=0;j<b[i].length;j++){
//                System.out.print(b[i][j]+" ");
//                if(b[i][j]>max){
//                    max=b[i][j];
//                }
//            }
//            System.out.println();
//        }
//        System.out.println("max of the arrays is= "+ max);

        //print the min element in arrays
//        int c[][]=new int[3][4];
//        for(int i=0;i<c.length;i++){
//            for(int j=0;j<c[i].length;j++){
//                System.out.println("provide value for row= "+i+" and column= "+j);
//                c[i][j]=sc.nextInt();
//
//            }
//        }
//        int  min=c[0][0];
//        for(int i=0;i<c.length;i++){
//            for(int j=0;j<c[i].length;j++){
//                System.out.print(c[i][j]+" ");
//                if(c[i][j]<min){
//                    min=c[i][j];
//                }
//            }
//            System.out.println();
//        }
//        System.out.println("min of the arrays is= "+ min);

        //print diagonl element and find sum of diagonal element
//        int d[][] = new int[3][3];
//        for(int i=0;i<d.length;i++){
//            for(int j=0;j<d[i].length;j++){
//                System.out.println("enter value for row= "+i+" and column= "+j);
//                d[i][j]=sc.nextInt();
//            }
//        }
//        for(int i=0;i<d.length;i++){
//            for(int j=0;j<d[i].length;j++){
//                System.out.print(d[i][j]+" ");
//            }
//            System.out.println();
//        }
//        int sum = 0;
//        System.out.println("diagonal element is: ");
//        for(int i=0;i<d.length;i++){
//            for(int j=0;j<d[i].length;j++){
//                if(d[i]==d[j]){
//                    System.out.print( d[i][j] + ", ");
//                    sum = sum + d[i][j];
//                }
//            }
//        }
//        System.out.println();
//        System.out.println("sum of the diagonal element  is= "+ sum);
//
        //search element is matrix
//        int mat[][] = new int[3][3];
//        for(int i=0;i<mat.length;i++){
//            for(int j=0;j<mat[i].length;j++){
//                System.out.println("enter value for row= "+i+" and column= "+j);
//                mat[i][j]=sc.nextInt();
//            }
//        }
//        for(int i=0;i<mat.length;i++){
//            for(int j=0;j<mat[i].length;j++){
//                System.out.print(mat[i][j]+" ");
//            }
//            System.out.println();
//        }
//        int search;
//        System.out.println("enter element value for search: ");
//        search = sc.nextInt();
//        for(int i=0;i<mat.length;i++){
//            for(int j=0;j<mat[i].length;j++){
//              if(mat[i][j]==search){
//                  System.out.println("index of row is: "+ i + " and colume is: " + j);
//              }
//            }
//        }

        //check matrix is symetric and not symetric
//        System.out.println("enter the size of matrix row/column: ");
//        int n=sc.nextInt();
//        int check[][] = new int[n][n];
//        for(int i=0;i<check.length;i++){
//            for(int j=0;j<check[i].length;j++){
//                System.out.println("enter value for row= "+i+" and column= "+j);
//                check[i][j]=sc.nextInt();
//            }
//        }
//        System.out.println("the matrix ");
//        for(int i=0;i<check.length;i++) {
//            for (int j = 0; j < check[i].length; j++) {
//                System.out.print(check[i][j] + " ");
//            }
//            System.out.println();
//        }
//        boolean symetric = true;
//        for(int i=0;i<check.length;i++){
//            for(int j=0;j<check[i].length;j++){
//                if(check[i][j]!=check[j][i]) {
//                    symetric = false;
//                }
//            }
//        }
//        if(symetric) {
//            System.out.println("is symetric");
//        }else{
//            System.out.println("is not symetric");
//        }

        //find decending order in 1D Array
//        int arr[] = new int[5];
//        System.out.println("enter the elements of the array");
//        for(int i=0;i<arr.length;i++){
//            arr[i]=sc.nextInt();
//        }
//        for(int i=0;i<arr.length-1;i++){
//            for(int j=i+1;j<arr.length;j++) {
//                if (arr[i] < arr[j]) {
//                    int store = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = store;
//                }
//            }
//
//        }
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }

    }
}
