import java.util.*;
class functional_recursion
{
    public static int f(int a)
    {
        if(a==0){
            return 0;
        }
        else{
            return a+f(a-1);
        }
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value?");
        int a=sc.nextInt();
        int sum=f(a);
        System.out.println(sum);
    }
}