public class Min_number {
    public static void main(String[] args) {
        int[] arr={12,26,38,-44,55,64,72};
        int result=min(arr);
        System.out.println("result is :"+result);
    }
    static int min(int[] arr)
    {
        int min=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
            }
        }
        return min;
    }
}
