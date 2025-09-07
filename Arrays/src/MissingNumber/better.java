package MissingNumber;

import java.util.HashMap;

public class better {
    public static void main(String[] args) {
        int arr[]={1,2,4,5};
        int ans=MissingNumber(arr);
        System.out.println(ans);
    }
    static int MissingNumber(int[] arr)
    {
        int n=arr.length;
        int hash[]=new int[n+2];
        for (int i=0;i<n;i++)
        {
            hash[arr[i]]++;
        }
        for(int i=1;i<n;i++)
        {
            if(hash[i]==0)
            {
                return i;
            }
        }
        return -1;
    }
}
