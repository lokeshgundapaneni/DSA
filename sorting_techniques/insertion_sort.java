import java.util.*;
class insertion_sort
{
    public static int[] insertion_sort(int arr[],int n)
    {
        for(int i=1;i<n;i++)
        {
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key)
            {
                arr[j+1]=arr[j];
                j=j-1;
            }
            arr[j+1]=key;
        }
        return arr;
    }
    public static void main(String args[])
    {
        System.out.println("enter the no of elements in the array");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("enter the elements in the arrray");
        int[] arr =new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Array before sorting:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println(" ");
        insertion_sort(arr,n);
        System.out.println("Array after sorting:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}