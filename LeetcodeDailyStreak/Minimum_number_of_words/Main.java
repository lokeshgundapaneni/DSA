import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        String text = "hello world";
        String brokenLetters = "ad";
        Solution s=new Solution();
        int res=s.canBeTypedWords(text,brokenLetters);
        System.out.println(res);
    }
}
class Solution {
    public int canBeTypedWords(String text, String brokenLetters)
    {
        Set<Character> broken = new HashSet<>();
        String[] words=text.split(" ");
        for(char c:brokenLetters.toCharArray())
        {
            broken.add(c);
        }
        int count=0;
        for(String w:words)
        {
            boolean canType=true;
            for(char c:w.toCharArray())
            {
                if(broken.contains(c))
                {
                    canType=false;
                    break;
                }
            }
            if(canType)
            {
                count++;
            }
        }
        return count;
    }
}