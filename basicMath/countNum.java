import java.util.Scanner;

class countNum {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int count=0;
        while (num > 0) {
            int digit = num % 10; 
            System.out.println(digit); 
            count=count+1;
            num = num / 10; 
        }
        System.out.println("number of digits:"+count);
        sc.close();
    }
}