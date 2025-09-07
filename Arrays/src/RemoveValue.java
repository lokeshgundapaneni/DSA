public class RemoveValue {
    public static void main(String[] args) {
        int nums[]={10,20,30,40,40,50,60,70};
        int val=40;
        System.out.println(removeElement(nums,val));
    }
    static int removeElement(int[] nums, int val) {
        int i=0;
        for(int j=0;j<nums.length;j++)
        {
            if(nums[j]!=val)
            {
                nums[i]=nums[j];
                i++;
            }
        }
        return i;
    }
}
