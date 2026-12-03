package arrays.Solved_Problem;

public class Array_problem_List1 {
    //solve pivot index method in brut force method
    static void print(int[] arr){
//        int a=0;
//        int b=0;
//        for(int i=1;i<arr.length-1;i++){
//            for(int j=i+1;j<arr.length;j++){
//                a+=arr[j];
//            }
//            for(int k=0;k<i;k++){
//                b+=arr[k];
//            }
//            if(a==b){
//                System.out.print(arr[i]+" ");
//                break;
//            }
//            a=0;
//            b=0;
//        }
        int n=arr.length;
        int leftsum[]=new int[n];
        int rightsum[]=new int[n];
        leftsum[0]=arr[0];
        for(int i=1;i<n;i++){
            leftsum[i]=leftsum[i-1]+arr[i];
        }
        rightsum[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i--){
            rightsum[i]=rightsum[i+1]-leftsum[i];
        }
        for(int i=0;i<n;i++){
            if(leftsum[i]==rightsum[i]){
                System.out.println(i+" ");
            }
        }
    }

    //Two sum problem
    static int[] twoSum(int[] arr, int target){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==target){
                    return new int[]{arr[i],arr[j]};
                }
            }
        }
        return null;
    }

    //Maximum subarray
    static int maxsubarraySum(int[] arr){
        int n=arr.length;
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            max=Math.max(sum,max);
            if(sum<0){
                sum=0;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr={0,1,2,3,2,1};
        print(arr);

        //Two sum problem
//        int[] arr={1,5,6,3,4,6};
//        int a[] = twoSum(arr,6);
//        System.out.println(a[0]+" "+a[1]);

        //Maximum subarray
//        int[] arr={-2,1,-3,4,-1,2,1,-5,4};
//        int ans=maxsubarraySum(arr);
//        System.out.println("Maxsubarray= "+ans);
    }
}
