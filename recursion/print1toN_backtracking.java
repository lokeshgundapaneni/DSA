import java.util.*;
class print1toN_backtracking
{
    public static void f(int i,int x)
    {
        if(i<1)
        {
            return;
        }
        f(i-1,x);
        System.out.println(i);
    }
    public static void main(String args[])
    {
        System.out.println("enter the number:");
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        f(N,N);
    }
}