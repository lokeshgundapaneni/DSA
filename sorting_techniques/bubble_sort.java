import java.util.*;
class bubble_sort
{
    public static int[] bubble_sort(int[] arr,int n)
    {
        for(int i=n-1;i>=1;i--)
        {
            int doSwap=0;
            for(int j=0;j<=i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    doSwap=1;
                }
            }
            if (doSwap==0) {
                break;
            }
                System.out.println("run");
        }return arr;
    }
    public static void main(String args[])
    {
        System.out.println("enter the number of elements in the array");
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Array before sorting:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println(" ");
        bubble_sort(arr,n);
        System.out.println("Array after sorting:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}