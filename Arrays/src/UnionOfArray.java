import java.util.Arrays;

public class UnionOfArray {
    public static void main(String[] args) {
        int arr1[] = {10, 20, 3, 54, 54, 98, 85};
        int arr2[] = {25, 3, 54, 98, 45, 72};

        int[] result = union(arr1, arr2);

        System.out.println("Union of the two arrays:");
        for (int x : result) {
            System.out.print(x + " ");
        }
    }

    static int[] union(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] merged = new int[n1 + n2];

        System.arraycopy(arr1, 0, merged, 0, n1);
        System.arraycopy(arr2, 0, merged, n1, n2);

        Arrays.sort(merged);

        int[] temp = new int[merged.length];
        int index = 0;

        temp[index++] = merged[0];
        for (int i = 1; i < merged.length; i++) {
            if (merged[i] != merged[i - 1]) {
                temp[index++] = merged[i];
            }
        }

        return Arrays.copyOf(temp, index);
    }
}
