import java.util.*;
class Swapping
{
    public static void swap(int[] i,int a,int b)
    {
        int temp=i[a];
        i[a]=i[b];
        i[b]=temp;
    }
    public static void f(int i,int a[],int n)
    {
        if(i>=n/2)
        {
            return;
        }
        swap(a,i,n-i-1);
        f(i+1,a,n);
    }
    public static void main(String args[])
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the no of elements");
       int n=sc.nextInt();
       int a[]=new int[n];
       System.out.println("enter the elements of the array :");
       for(int i=0;i<n;i++)
       {
        a[i]=sc.nextInt();
       }
       System.out.print("given array :");
       for(int x:a)
       {
        System.out.print(x+" ");
       }
        System.out.println();
       f(0,a,n);
       System.out.print("revrsed array :");
       for(int y:a)
       {
        System.out.print(y+" ");
       }
    }
}