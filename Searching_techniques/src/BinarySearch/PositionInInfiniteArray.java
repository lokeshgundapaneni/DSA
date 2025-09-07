package BinarySearch;

public class PositionInInfiniteArray {
    public static void main(String[] args) {
        int[] arr={1,5,7,9,12,15,19,21,23,27,29};
        int target=15;
        System.out.println(ans(arr,target));
    }
    static int ans(int[] arr,int target)
    {
        int start=0;
        int end=1;
        while(arr[end]<target)
        {
            int temp=end+1;
            end=end+(end-start+1)*2;
            start=temp;
        }
        return binarySearch(arr,target,start,end);
    }
    static int binarySearch(int[] arr,int target,int start,int end)
    {
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]>target)
            {
                end=mid-1;
            } else if (arr[mid]<target)
            {
                start=mid+1;
            }
            else
            {
                return mid;
            }
        }
        return -1;
    }
}
