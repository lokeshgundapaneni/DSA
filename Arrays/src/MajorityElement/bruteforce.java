package MejorityElement;

public class bruteforce {
    public static void main(String[] args) {
        int arr[]={1,2,2,2,6,2,45,2,2,4,2,6};
        System.out.println(mejority(arr));
    }
    static int  mejority(int[] arr)
    {
        int n=arr.length;
        for(int i=0;i<n;i++)
        {
            int cnt=0;
            for(int j=0;j<n;j++)
            {
                if(arr[j]==arr[i])
                {
                    cnt++;
                }
            }
            if(cnt>n/2)
            {
                return arr[i];
            }
        }
        return -1;
    }
}
