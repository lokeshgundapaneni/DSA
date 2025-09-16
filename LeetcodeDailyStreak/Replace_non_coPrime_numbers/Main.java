import java.util.ArrayList;
import java.util.List;

public class Main {
    public static  void main(String[] args) {
        int[] nums={48757};
        Solution s=new Solution();
        List<Integer> num = s.replaceNonCoprimes(nums);
        for (int x : num) {
            System.out.println(x);
        }
    }
}
class Solution {
    public List<Integer> replaceNonCoprimes(int[] nums) {
        List<Integer> num = new ArrayList<>();
        int i = 0;
        while (i < nums.length) {
            int current = nums[i];
            while (i + 1 < nums.length) {
                int g = gcd(current, nums[i + 1]);
                if (g > 1) {
                    current = lcm(current, nums[i + 1], g);
                    i++;
                } else {
                    break;
                }
            }
            num.add(current);
            while (num.size() > 1)
            {
                int last = num.get(num.size() - 1);
                int secondLast = num.get(num.size() - 2);
                int g = gcd(last, secondLast);
                if (g > 1)
                {
                    int merged = lcm(last, secondLast, g);
                    num.remove(num.size() - 1);
                    num.remove(num.size() - 1);
                    num.add(merged);
                }
                else
                {
                    break;
                }
            }
            i++;
        }
        return num;
    }
    private int gcd(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }
    private int lcm(int a, int b, int g) {
        return (int)((long) a / g * b);
    }
}
