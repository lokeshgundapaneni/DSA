package BinarySearch;

public class IndexOfPeakElement {
    public static void main(String[] args) {
        int[] arr={0,1,2,3,4,1};
        int peak=search(arr);
        System.out.println("peak value is at:"+peak);
    }
    static int search(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        int mid;
        while (start < end) {
            mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1])
            {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return end;
    }
}
