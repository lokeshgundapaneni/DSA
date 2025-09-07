package MissingNumber;

import java.util.Arrays;

public class Bruteforce {
    public static void main(String[] args) {
        int[] arr ={1,2,4,5};
        int ans=MissingNumber(arr);
        System.out.println(ans);
    }
    static int MissingNumber(int[] num) {
        int n = num.length;
        for (int i = 1; i < n; i++) {
            int flag = 0;
            for (int j = 0; j < n; j++) {
                if (num[j] == i) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                return i;
            }
        }
        return -1;
    }
}
