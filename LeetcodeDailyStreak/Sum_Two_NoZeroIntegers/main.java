import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[] result = sol.getNoZeroIntegers(num);
        System.out.println(result[0] + " " + result[1]);
    }
}
class Solution {
    public int[] getNoZeroIntegers(int num) {
        int temp = (int)Math.ceil(num / 2.0);
        while (String.valueOf(temp).contains("0") || String.valueOf(num - temp).contains("0")) {
            temp++;
        }
        return new int[]{temp, num - temp};
    }
}
