import java.util.*;
class print1ToN
{
    public static void f(int i,int x)
    {
        if(i>x)
        {
            return;
        }
        System.out.println(i);
        f(i+1,x);
    }
    public static void main(String args[])
    {
        System.out.println("enter the NUMBER:");
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        f(1,N);
    }
}