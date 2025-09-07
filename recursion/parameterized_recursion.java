import java.util.*;
class parameterized_recursion
{
    public static void f(int a,int sum)
    {
        if(a<1)
        {
            System.out.println("sum is: "+sum);
            return;
        }
        f(a-1,sum+a);
    }
   public static void main(String args[])
   {
    System.out.println("enter the number :");
    Scanner sc=new Scanner(System.in);
    int x=sc.nextInt();
    f(x,0);
   }
}