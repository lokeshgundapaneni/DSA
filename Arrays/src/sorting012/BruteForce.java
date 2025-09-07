package sorting012;

import java.util.Arrays;

public class BruteForce {
    public static void main(String[] args) {
        int arr[] = {1, 0, 1, 0, 2, 1, 0, 2, 2, 2, 1};
        int low = 0;
        int high = arr.length - 1;

        MergeSort(arr, low, high);

        System.out.println(Arrays.toString(arr)); // Correct way to print an array
    }

    public static void MergeSort(int[] arr, int low, int high) {
        if (low >= high) return; // Fix base condition

        int mid = low + (high - low) / 2; // Correct mid calculation

        MergeSort(arr, low, mid);
        MergeSort(arr, mid + 1, high);

        merge(arr, low, mid, high); // Correct merging
    }

    public static void merge(int[] arr, int low, int mid, int high) {
        int n=arr.length;
        int[] temp =new int[high-low+1];
        int l=low;
        int r=mid+1;
        int index=0;
        while(l<=mid&&r<=high)
        {
            if(arr[l]<arr[r])
            {
                temp[index++]=arr[l];
                l++;
            }
            else
            {
                temp[index++]=arr[r];
                r++;
            }
        }
        while(l<=mid)
        {
            temp[index++]=arr[l];
            l++;
        }
        while(r<=high)
        {
            temp[index++]=arr[r];
            r++;
        }
        System.arraycopy(temp, 0, arr, low, temp.length);
    }
}
