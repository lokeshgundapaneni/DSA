public class reversing_array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;

        System.out.println("Original array:");
        printArray(arr);

        reverse(arr, n);

        System.out.println("Reversed array:");
        printArray(arr);
    }

    public static void reverse(int[] arr, int n) {
        int left = 0;
        int right = n - 1;

        while (left < right) {
            // Swap arr[left] and arr[right]
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
