package arrays.Array;

import java.util.HashMap;
import java.util.Scanner;

public class ArrayManipulationProblem {
    //Shift array elements by 1 position
    static void shiftArrayBy1(int[] arr){
        int n=arr.length;
        int temp=arr[n-1];
        for(int i=arr.length-1;i>=1;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=temp;
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    //Shift array elements by k position
    static void shiftArrayByK(int[] arr,int k){
        int n=arr.length;
         k=k%n;
        //reverse an array
        for(int i=0;i<n/2;i++){
            int temp=arr[i];
            arr[i]=arr[n-i-1];
            arr[n-i-1]=temp;
        }
        //reverse by k element
            for(int i=0;i<k/2;i++){
                int temp=arr[i];
                arr[i]=arr[k-i-1];
                arr[k-i-1]=temp;
        }
            //reverse by n-k element
            int a=k;
            int b=n-1;
            while(a<=b){
                int temp=arr[a];
                arr[a]=arr[b];
                arr[b]=temp;
                a++;b--;
            }
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }
    }
    //Reverse an Array
    static void reverseArray(int[] arr){
        int n= arr.length;
        int i=0;
        int j=n-1;
        while(i<=j){
            //swap
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            //i ko aage badavo
            i++;
            //j ko piche karo
            j--;
        }
        //print
        for(int k:arr){
            System.out.print(k+" ");
        }
    }

    //find the mode of the array
    static int getMode(int[] arr){
        HashMap<Integer,Integer> freq= new HashMap<>();
        for(int num:arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }  
        int maxfreq=-1;
        int maxfreqWaliKey=-1;
        for(int key:freq.keySet()){
            int currentKey=key;
            int currrentKeyFreq=freq.get(key);
            if(currrentKeyFreq>maxfreq){
                maxfreq=currrentKeyFreq;
                maxfreqWaliKey=currentKey;
            }
        }
        return maxfreqWaliKey;
    }

    //Identify elements with Higest and Lowest Freaquency
    static int[] getHigestLowestfreqElements(int[] arr){
        HashMap<Integer,Integer> freq= new HashMap<>();
        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        int highestfreq=Integer.MIN_VALUE;
        int highestfreqWaliKey=-1;
        int lowestfreq=Integer.MAX_VALUE;
        int lowestfreqWaliKey=-1;
        for(int key:freq.keySet()){
            int currentKey=key;
            int currrentKeyFreq=freq.get(key);
            if(currrentKeyFreq>highestfreq){
                highestfreq=currrentKeyFreq;
                highestfreqWaliKey=currentKey;
            }
            if(currrentKeyFreq<lowestfreq){
                lowestfreq=currrentKeyFreq;
                lowestfreqWaliKey=currentKey;
            }
        }
        return new int[]{highestfreqWaliKey,lowestfreqWaliKey};
    }
    static void main(String[] args) {
        //Shift array elements by 1 position
//        int arr[] ={2,3,4,5,6,1};
//        shiftArrayBy1(arr);

        //Reverse an Array
//        int arr[]={6,5,4,3,2,1};
//        reverseArray(arr);

        //find the mode of the array
        int arr[]={1,1,2,3,3,4,5,5,5,5,5};
        int ans=getMode(arr);
        System.out.println(ans);

        //Identify elements with Higest and Lowest Freaquency
//        int arr[]={1,1,2,3,3,4,5,5,5,5};
//        int ans[]=getHigestLowestfreqElements(arr);
//        System.out.println("Higest Freq Elements: "+ans[0]);
//        System.out.println("Lowest Freq Elements: "+ans[1]);

        //Shift array elements by k position
//        int arr[]={3,4,5,1,2};
//        shiftArrayByK(arr,2);
    }
}
