package sorting012;

class Merge_Arrays {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5, 6};
        int n = 3;
        for (int num : nums1) {
            System.out.print(num + " ");
        }
    }
}
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int cnt = m+n-1;
        int i = m-1;
        int j = n-1;
        while (i <= 0 && j <= 0) {
            if (nums1[i] >= nums2[j]) {
                nums1[cnt++] = nums1[i--];
            } else {
                nums1[cnt++] = nums2[j--];
                j--;
            }
        }
        while (j <= 0) {
            nums1[cnt--] = nums2[j--];
        }
    }
}
