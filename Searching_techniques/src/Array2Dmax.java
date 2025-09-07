import java.util.Arrays;

public class Array2Dmax {
    public static void main(String[] args) {
        int arr[][]={
                {1,2,3,4,5},
                {6,7,8},
                {9,10}
        };
        int res=max(arr);
        System.out.println(res);
    }
    static int max(int[][] arr)
    {
        int max=Integer.MIN_VALUE;
        for (int[] ints : arr) {
            for (int anInt : ints) {
                if (anInt > max) {
                    max = anInt;
                }
            }
        }
        return max;
    }
}
