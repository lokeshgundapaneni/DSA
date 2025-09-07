package sorting012;
//t.c=o(n)
//s.c=o(1)
import java.util.Arrays;

public  class better {
     public static void main(String[] args) {
         int arr[]={1, 0, 1, 0, 2, 1, 0, 2, 2, 2, 1};
         sorting(arr);
         System.out.println(Arrays.toString(arr));
     }
     public static void sorting(int arr[])
     {
         int cnt0=0;
         int cnt1=0;
         int cnt2=0;
         for(int i=0;i<arr.length;i++)
         {
             if(arr[i]==0)
             {
                 cnt0++;
             } else if (arr[i]==1) {
                 cnt1++;
             }
             else cnt2++;
         }
         int n= arr.length;
         for(int i=0;i<cnt0;i++)
         {
             arr[i]=0;
         }
         for (int i = cnt0; i <(cnt0+cnt1); i++) {
             arr[i]=1;
         }
         for (int i = (cnt0+cnt1); i < n ; i++) {
             arr[i]=2;
         }
     }
}