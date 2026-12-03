package arrays.Array;

public class Basic_problem {
    static int[] swap(int arr[]) {
        //swap alternate elements in array b
        for (int i = 0; i < arr.length - 1; i += 2) {
//            int temp = arr[i];
//            arr[i] = arr[i + 1];
//            arr[i + 1] = temp;
            //                 or
            arr[i] = arr[i] + arr[i + 1];
            arr[i + 1] = arr[i] - arr[i + 1];
            arr[i] = arr[i] - arr[i + 1];
        }
        return arr;
    }

    //Print Array Intersection element/Print Array common element
    static void commonelement(int arr[], int brr[]) {
        boolean[] visited = new boolean[brr.length];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < visited.length; j++) {
                if (arr[i] == brr[j] && !visited[j]) {
                    System.out.println(arr[i]);
                    visited[j] = true;
                    break;
                }
            } 
        }
    }

    //print reverse array
    static int[] reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
        return arr;
    }

    //print alternate extreame element in array
    static void extreamelement(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            System.out.print(arr[i] + " ");
            System.out.print(arr[arr.length - i - 1] + " ");
        }
        if (arr.length % 2 == 1) {
            System.out.println(arr[arr.length / 2]);
        }
    }

    //Find the average of array elements
    static double getAverage(int[] arr) {
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        double avg = sum / arr.length;
        return avg;
    }

    //Multiply each element of array by 10
    static int[] multiplyby10(int[] arr) {
        int size = arr.length;
        int newArr[] = new int[size];
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i] * 10;
        }
        return newArr;
    }

    //search for an element by array {linear search}
    static boolean getTarget(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }

    //Return sum of positive and negative numbers
    static int[] getPosNeg(int[] arr) {
        int size = arr.length;
        int pos = 0;
        int neg = 0;
        for (int i = 0; i < size; i++) {
            if (arr[i] > 0) {
                pos += arr[i];
            } else {
                neg += arr[i];
            }
        }
        int[] ans = {pos, neg};
        return ans;
    }

    //find first Unsorted element in array
    static int getUnsortedElement(int[] arr) {
        if(arr.length >=4 ) {
            if (arr[0] <= arr[1] && arr[2] <= arr[3] || arr[0] <= arr[1] && arr[1] <= arr[2] || arr[2] <= arr[3] && arr[1] <= arr[2]) {
                for (int i = 0; i < arr.length - 1; i++) {
                    if(arr[0]>arr[1]){
                        return arr[0];
                    }
                    if (arr[i + 1] < arr[i]) {
                        return arr[i+1];
                    }
                }
            } else {
                for (int i = 0; i < arr.length - 1; i++) {
                    if(arr[0]<arr[1]){
                        return arr[0];
                    }
                    if (arr[i + 1] > arr[i]) {
                        return arr[i];
                    }
                }
            }
        }

        return 0;
    }


    public static void main(String[] args) {
        //swap alternate elements in array
//        int arr[]={2,1,4,3,6,5,7};
//        int ans[]=swap(arr);
//        System.out.println("Printing ans array");
//        for(int i:ans){
//            System.out.print(i+" ");
//        }

        //Print Array Intersection element/Print Array common element
//        int arr[] = {2,3,6,98,3};
//        int brr[] = {2,3,6,5,4};
//        commonelement(arr,brr);

        //print reverse array
//        int arr[]={6,5,4,3,2,1};
//        int ans[] =reverse(arr);
//        for(int i:ans){
//            System.out.println(i+" ");
//        }

        //print alternate extreame element in array
//        int[] arr = {1,2,3,4,5,6,7,8,9};
//        extreamelement(arr);

        //Find the average of array elements
//        int arr[]={1,2,3,4,5,6,7,8,9,10};
//        System.out.println(getAverage(arr));

        //Multiply each element of array by 10
//        int[] arr = {1,2,3,4,5,6,7,8,9,10};
//        int[] ans=multiplyby10(arr);
//        for(int i:ans){
//            System.out.print(i+" ");
//        }

        //search for an element by array {linear search}
//        int arr[] = {1,2,3,45,6,7};
//        boolean ans=getTarget(arr,6);
//        System.out.println(ans);

        //Return sum of positive and negative numbers
//        int[] arr = {1,-2,3,-4,5};
//        int[] ans=getPosNeg(arr);
//        System.out.println("Positive sum of array is= "+ans[0]);
//        System.out.println("Negaive sum of array is= "+ans[1]);

        //find first Unsorted element in array
//        int arr[] = {2, 3, 5, 9, 6, 4};
//        int arr[] ={6,5,7,3,2,1};
        int[] arr = {1, 2, 3, 4, 0, 5};
        System.out.println(getUnsortedElement(arr));
    }
}