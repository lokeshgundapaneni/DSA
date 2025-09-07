package BinarySearch;

public class lowerbound {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50,60,70};
        int x=25;
        int result1=bruteforce(arr,x);
        System.out.println("result is :"+result1);
        int result2=optimal(arr,x);
        System.out.println("result is :"+result2);
    }
    static int bruteforce(int[] arr,int x)
    {
        int n=arr.length;
        for (int i = 0; i < n; i++) {
            if (arr[i] >= x) {
                return i;
            }
        }
        return n;
    }
    static int optimal(int[] arr,int x)
    {
        int n= arr.length;
        int l=0;
        int r=n-1;
        int ans=n;
        while(l<=r) {
            int mid = (l + r) / 2;
            if (arr[mid] >= x) {
                ans=mid;
                r=mid-1;
            }
            else {
                l=mid+1;
            }
        }
        return ans;
    }
}
