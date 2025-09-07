package LeetcodeDailyStreak.SumUptoZero;

class Solution
{
    public int[] sumZero(int n)
    {
        int[] arr=new int[n];
        int i=0;
        int count=1;
            if(n%2==1)
            {
                arr[i++]=0;
            }

            while(i<n)
            {
                arr[i++]=1*count;
                arr[i++]=-1*count;
                count++;
            }
            return arr;
    }
}
public class main {
    public static void main(String[] args) {
        Solution s=new Solution();
        int arr[]=s.sumZero(5);
        for(int a:arr)
        {
            System.out.print(a +" ");
        }
    }
}
