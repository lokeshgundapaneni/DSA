package BinarySearch.firstAndLastOccurance;

public class UsingBinarySearch {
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
        int f=first(arr, n, x);
        if(f==-1)
        {
            return new int[]{-1,-1};
        }
        int l=last(arr, n, x);
        return new int[]{f,l};
    }
    static int first(int[] arr,int n,int x)
    {
        int l=0;
        int r=n-1;
        int first=-1;
        while(l<=r)
        {
            int mid=(l+r)/2;
            if(arr[mid]==x)
            {
                first=mid;
                r=mid-1;
            } else if (arr[mid]<x)
            {
                l=mid+1;
            }
            else
            {
                r=mid-1;
            }
        }
        return first;
    }
    static int last(int[] arr,int n,int x)
    {
        int l=0;
        int r=n-1;
        int last =-1;
        while(l<=r)
        {
            int mid=(l+r)/2;
            if(arr[mid]==x)
            {
                last =mid;
                l=mid+1;
            } else if (arr[mid]<x)
            {
                l=mid+1;
            }
            else
            {
                r=mid-1;
            }
        }
        return last;
    }
}
