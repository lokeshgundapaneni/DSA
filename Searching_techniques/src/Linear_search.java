public class Linear_search {
    public static void main(String args[])
    {
        int arr[]={10,20,30,40,50,6,05};
        Linear_search LS=new Linear_search();
        int result=LS.Lsearch(arr,6);
        System.out.println("result is :"+result);
    }
    static int Lsearch(int[] arr,int target)
    {
        if(arr.length<=0)
        {
            return -1;
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==target)
            {
                return i;
            }
        }
        return -1;
    }

}