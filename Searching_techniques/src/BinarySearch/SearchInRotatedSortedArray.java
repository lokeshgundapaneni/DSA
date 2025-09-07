package BinarySearch;

public class SearchInRotatedSortedArray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        int target=5;
        int result=search(arr,target);
        System.out.println(result);

    }
    static int search(int[] arr, int target) {
        int start=0;
        int end=arr.length-1;
        int pivot=pivot(arr);
        if(pivot==-1)
        {
            return binarySearch(arr,target,start,end);
        }
        if(arr[pivot]==target)
        {
            return pivot;
        }
        if(arr[start]<=target)
        {
            return binarySearch(arr,target,start,pivot-1);
        }
            return binarySearch(arr,target,pivot+1,end);
    }
    static int pivot(int[] arr)
    {
        int start=0;
        int end=arr.length-1;
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if((mid>0)&&(arr[mid]<arr[mid-1])){
                return mid-1;
            }
            if((mid<arr.length-1)&&(arr[mid]>arr[mid+1]))
            {
                return mid;
            }
            if(arr[start]<=arr[mid])
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }
        }
        return -1;
    }
    static int binarySearch(int[] arr,int target,int start,int end)
    {
        while(start<=end)
        {
            int mid=(start+end)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(arr[mid]>target)
            {
                end=mid-1;
            }
            else
            {
                start=mid+1;
            }

        }
        return -1;
    }
}
