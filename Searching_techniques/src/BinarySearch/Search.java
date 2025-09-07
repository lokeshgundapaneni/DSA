package BinarySearch;

public class Search {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 52, 63, 83, 98};
        int n = arr.length;
        int ele = 83;
        int result = BinarySearch(arr, n, ele);

        if (result == -1)
            System.out.println("Element not found");
        else
            System.out.println("Element found at index: " + result);
    }

    static int BinarySearch(int arr[], int n, int ele) {
        int l = 0;
        int r = n - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (arr[mid] == ele)
                return mid;

            if (arr[mid] < ele)
                l = mid + 1;
            else
                r = mid - 1;
        }
        return -1;
    }
}
