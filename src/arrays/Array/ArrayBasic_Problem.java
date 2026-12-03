package arrays.Array;

public class ArrayBasic_Problem {
//    sort an array of 0s and 1s
    static void sortArray(int[] arr){
        int i=0;
        int j=arr.length-1;
        while(i<j){
            if(arr[i]==1&&arr[j]==0) {
                //swap
                arr[i] = 0;
                arr[j] = 1;
            }
            if(arr[i]==0){
                i++;
            }
            if(arr[j]==1){
                j--;
            }
        }
        for (int k:arr){
            System.out.print(k+" ");
        }
    }

    //Missing number
    static void missingNumber(int[] arr){
        int n=arr.length;
        int xorSum=0;
        for(int i=0;i<n;i++){
            xorSum=xorSum^arr[i];
        }
        //xor with all the element in the range
        for(int i=0;i<=n;i++){
            xorSum=xorSum^i;
        }
        System.out.println("xorSum="+xorSum);
    }

    //find the unique element in array
    static void findUniqueElement(int[] arr){
        int xorSum=0;
        for(int i=0;i<arr.length;i++){
            xorSum=xorSum^arr[i];
        }
        System.out.println("xorSum="+xorSum);
    }

    //sort an array in 0 , 1 , 2
    static void sorting(int[] arr){
        int i=0;
        int j=0;
        int k=arr.length-1;
        while(j<=k){
            if(arr[j]==1){
                j++;
            }
            else if(arr[j]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j++;
            }
             else {
                int temp=arr[j];
                arr[j]=arr[k];
                arr[k]=temp;
                k--;
            }
        }
        for(int k1:arr){
            System.out.print(k1+" ");
        }
    }
    public static void main(String[] args) {
        //sort an array of 0s and 1s
//        int arr[]={1,0,1,0,1,0};
//        sortArray(arr);

        //Missing number
        int arr[]={2,1,0,3,4,5};
        missingNumber(arr);

        //find the unique element in array
//        int arr[]={1,2,3,1,2,3,4};
//        findUniqueElement(arr);

        //sort an array in 0 , 1 , 2
//        int arr[]={0,1,2,2,0,0,1};
//        sorting(arr);
    }
}
