import java.util.Scanner;

public class Main {
    public static boolean doesAliceWin(String s) {
        int vowels = 0;
        for (char ch : s.toCharArray()) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            }
        }
        return vowels > 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        boolean result = doesAliceWin(s);
        System.out.println(result);
    }
}
