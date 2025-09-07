import java.util.Scanner;

class ExtractNum {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        
        // Iterate until num becomes 0
        while (num > 0) {
            int digit = num % 10; // Get the last digit
            System.out.println(digit); // Print the last digit
            num = num / 10; // Remove the last digit
        }

        // Close the scanner
        sc.close();
    }
}
