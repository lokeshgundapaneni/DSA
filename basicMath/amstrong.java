import java.util.Scanner;

class Armstrong {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int sum = 0;
        int n = num;  // Store the original number
        
        // Calculate the number of digits
        int numberOfDigits = String.valueOf(num).length();

        // Calculate the sum of the digits raised to the power of numberOfDigits
        while (num > 0) {
            int digit = num % 10; 
            sum = sum + (int) Math.pow(digit, numberOfDigits);
            num = num / 10; 
        }

        // Print the sum
        System.out.println("Sum of the digits raised to the power of " + numberOfDigits + ": " + sum);

        // Compare original number with the sum
        if (n == sum) {  // Compare with the original number 'n'
            System.out.println("It is an Armstrong number");
        } else {
            System.out.println("It is not an Armstrong number");
        }
        sc.close();
    }
}
