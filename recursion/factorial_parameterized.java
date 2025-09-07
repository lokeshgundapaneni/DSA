import java.util.*;
class factorial_parameterized
{
    public static void fact(int x,int y)
    {
        if(x==0)
        {
            System.out.println("factorial is: "+y);
            return;
        }
        fact(x-1,y*x);
    }
    public static void main(String args[])
    {
        System.out.println("enter the number :");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        fact(x,1);
    }
}