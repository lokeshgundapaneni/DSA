package BinarySearch.firstAndLastOccurance;

public class UsingLowerAndUpper {
    public static void main(String[] args) {
        int[] arr ={1,6,8,9,12,15,22,22,25,26,29,35};
        int x=22;
        int n= arr.length;
        int[] ans =UsingBounds(arr,n,x);
        for(int result:ans)
        {
            System.out.println(result);
        }
    }
    static int[] UsingBounds(int[] arr,int n,int x)
    {
        int lb=first(arr,n,x);
        if(lb ==n || arr[lb]!=x)
        {
            return new int[]{-1,-1};
        }
        else
        {
            return new int[]{lb,last(arr, n, x)-1};
        }
    }
    static int first(int[] arr ,int n,int x)
    {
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
    static int last(int[] arr,int n,int x)
    {
        int l=0;
        int r=n-1;
        int ans=n;
        while(l<=r) {
            int mid = (l + r) / 2;
            if (arr[mid] > x) {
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
