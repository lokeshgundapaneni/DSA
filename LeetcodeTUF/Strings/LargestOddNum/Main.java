package LeetcodeTUF.Strings.LargestOddNum;

public class Main {
    public static void main(String[] args) {
        Solution s=new Solution();
        String l=s.largestOddNumber("35427");
        System.out.println(l);
    }

}
class Solution
{
    String sol;
    public String largestOddNumber(String num)
    {
        int i=num.length()-1;;
        while(i>=0)
        {
            int digit = num.charAt(i)-'0';
            if(digit%2==1)
            {
                return num.substring(0,i+2);
            }
            i--;
        }
        return "";
    }
}
