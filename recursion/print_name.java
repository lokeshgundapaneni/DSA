import java.util.Scanner;

public class print_name{
    public static String f(int i, int a) {
        if (i > a) {
            return "";
        } else {
            System.out.println("lokesh");
            return f(i + 1, a);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value?");
        int a = sc.nextInt();
        int i = 1;
        f(i, a);
    }
}
