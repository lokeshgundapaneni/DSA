public class Jump {
    public static void main(String[] args) {
        int[] nums={2,3,1,1,4};
        System.out.println(canJump(nums));

    }
    public static boolean canJump(int[] nums) {
        if(nums[0]<0){
            return false;
        }
        if((nums.length==1) || (nums[0]>=nums.length-1)){
            return true;
        }
        int length=nums.length;
        int i=0;
        int range=nums[0];
        int p=0;
        while(range!=0){
            int max=Integer.MIN_VALUE;
           // int j=i;
            for(int j=1;j<=range;j++){
                if(nums[i+j] >= max){
                    max=nums[i+j];
                    p=i+j;
                }
                max--;
            }
            if(p==i){
                return false;
            }
            i=p;
            range=nums[i];
            if((i+range)>=length-1){
                return true;
            }
        }
        return false;
    }
}


