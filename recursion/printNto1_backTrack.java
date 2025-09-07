
import java.util.Scanner;
class printNto1_backTrack{
    public static String f(int i,int n)
    {
        if(i>n)
        {
            return " ";
        }
        else
        {   f(i+1,n);
            System.out.println(i);
            return " ";
        }
    }

    public static void main(String[] args)
        {
            Scanner sc= new Scanner( System.in );
            System.out.print("Enter the value of n : ");
            int n = sc.nextInt();
            int i=1;
            f(i,n);
        }
}