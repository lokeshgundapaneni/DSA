package MejorityElement;

public class optimal {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 2, 3, 2, 1, 3, 4, 1, 3, 2, 2, 2};
        System.out.println(majorityElement(arr));
    }
    static int majorityElement(int[] arr) {
        int n = arr.length;
        int ele=0, cnt = 0;
        for (int num : arr) {
            if (cnt == 0) {
                ele = num;
                cnt = 1;
            } else if (num == ele) {
                cnt++;
            } else {
                cnt--;
            }
        }
        int count = 0;
        for (int num : arr) {
            if (num == ele) {
                count++;
            }
        }
        return (count > n / 2) ? ele : -1;
    }
}
