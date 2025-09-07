package BinarySearch;

public class FindASquareroot {
    public static void main(String[] args) {
        int num=38;
        System.out.println(square(num));
    }
    static int square(int num)
    {
        int low=0;
        int high=num;
        int ans=0;
        for (int i = 0; i < num; i++)
        {
            int mid=low+(high-low)/2;
            if(mid*mid<=num)
            {
                ans=mid;
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
        return ans;
    }
}
