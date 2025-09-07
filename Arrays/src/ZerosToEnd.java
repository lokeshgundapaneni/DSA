public class ZerosToEnd {
    public static void main(String[] args) {
        int arr[]={12,45,0,21,05,40,0,5415,0,6,0};
        int[] arr1=end(arr);
        for(int x:arr1)
        {
            System.out.print(x+" ");
        }
    }
    static int[] end(int[] nums)
    {
        int n=nums.length;
        int j=-1;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==0)
            {
                j=i;
                break;
            }
        }
        for(int i=j+1;i<n;i++)
        {
            if(nums[i]!=0)
            {
                int temp=nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
                j++;
            }
        }
        return nums;
    }
}
