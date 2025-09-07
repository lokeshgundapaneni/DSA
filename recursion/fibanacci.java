import java.util.*;
class fibanacci
{
    public static int fib(int n)
        {
            if(n<=1)
            {
                return n;
            }
            int first=fib(n-1);
            int second=fib(n-2);
            return first+second;
        }
    public static void main(String args[])
    {
        System.out.println("enter the number N:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int result=fib(n);
        System.out.println("Fibonacci of " + n + " is " + result);
    }
}
