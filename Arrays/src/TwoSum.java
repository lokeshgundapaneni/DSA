import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int arr[]={5,6,12,21,52};
        int[] ar=twoSum(arr,26);
        for(int x :ar)
        {
            System.out.print(x+" ");
        }
    }
    static int[] twoSum(int[] arr,int target)
    {
        int n=arr.length;
        int[] ans=new int[2];
        ans[0]=ans[1]=-1;
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int num=arr[i];
            int need=target-num;
            if(mp.containsKey(need))
            {
                ans[0]=mp.get(need);
                ans[1]=i;
                return ans;
            }
            mp.put(arr[i],i);
        }
        return ans;
    }
}
