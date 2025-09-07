import java.util.*;
class palindrome
{
    public static boolean palindrome(int i,String s)
    {
        int n=s.length();
        if(i>=n/2)
        {
            return true;
        }
        if(s.charAt(i)!=s.charAt(n-i-1))
        {
            return false;
        }
        return palindrome(i+1,s);
    }
    public static void main(String args[])
    {
        System.out.println("enter the string :");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        boolean B=palindrome(0,s);
        if(B==true)
        {
            System.out.println("palindrome");
        }
        else
        {
            System.out.println("not a palindrome");
        }
    }
}