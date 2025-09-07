package MissingNumber;

public class optimal1 {
    public static void main(String[] args) {
        int arr[]={1,2,4,5,};
        System.out.println(MissingValue(arr));
    }
    static int MissingValue(int[] arr)
    {
        int n=arr.length;
        int sum=n*(n+1)/2;
        int s=0;
        for(int i=0;i<n-1;i++)
        {
            s=s+arr[i];
        }
        int difference=sum-s;
        if(difference!=0)
        {
            return difference;
        }
        return -1;
    }
}
