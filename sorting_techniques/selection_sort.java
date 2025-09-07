import java.util.*;
class selection_sort
{
    public static int[] selection_sort(int[] arr,int n)
    {
        for(int i=0;i<n-2;i++)
        {
            int min=i;
            //using the inner loop for swapping
            for(int j=i+1;j<n;j++)
            {
                if(arr[j]<arr[min])
                min=j;
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
        return arr;
    }
    public static void main (String args[])
    {
        System.out.println("enter the no of elements in the array");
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
        selection_sort(arr,n);
        System.out.println("Array after sorting:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}