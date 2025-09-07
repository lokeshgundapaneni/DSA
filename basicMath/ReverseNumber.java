import java.util.Scanner;

class ReverseNumber {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int count=0;
        int rev_num=0;
        int n=num;
        while (num > 0) {
            int digit = num % 10; 
            System.out.println(digit); 
            rev_num=(rev_num*10)+digit;
            count=count+1;
            num = num / 10; 
        }
        System.out.println(rev_num);
        if(n==rev_num)
        {
            System.out.println("it is a palindrome");
        }
        else
        {
            System.out.println("it is not a palindrome");
        }
        System.out.println("number of digits:"+count);
        sc.close();
    }
}