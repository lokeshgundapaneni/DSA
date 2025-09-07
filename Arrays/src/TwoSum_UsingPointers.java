public class TwoSum_UsingPointers {
    public static void main(String[] args) {
        int[] arr ={5,6,12,21,52};
        int[] ar=twoSum(arr);
        for(int x :ar)
        {
            System.out.print(x+" ");
        }
    }
    static int[] twoSum(int[] arr)
    {
        int n=arr.length;
        int ans[]=new int[2];
            int left=0;
            int right=n-1;
            while(left<right) {
                if (arr[left] + arr[right] == 26) {
                    ans[0] = left;
                    ans[1] = right;
                    return ans;
                } else if (arr[left] + arr[right] > 26) {
                    right--;
                } else {
                    left++;
                }
            }
        return ans;
    }
}
