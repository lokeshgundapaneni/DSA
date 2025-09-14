import java.util.HashMap;
import java.util.HashSet;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution s=new Solution();
        String[] wordlist = {"KiTe","kite"};
        String[] queries = {"kite","Kite","KiTe"};
        String[] str=s.spellchecker(wordlist,queries);
        for(String d:str)
        {
            System.out.println(d);
        }
    }
}
class Solution {
    public String normalize(String word) {
        StringBuilder sb = new StringBuilder();
        for (char ch : word.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) >= 0) {
                sb.append('*');
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
    public String[] spellchecker(String[] wordlist, String[] queries) {
        HashSet<String> exactMatchSet = new HashSet<>(Arrays.asList(wordlist));
        HashMap<String, String> caseInsensitiveMap = new HashMap<>();
        HashMap<String, String> vowelInsensitiveMap = new HashMap<>();
        for (String word : wordlist) {
            String lowerCaseWord = word.toLowerCase();
            if (!caseInsensitiveMap.containsKey(lowerCaseWord)) {
                caseInsensitiveMap.put(lowerCaseWord, word);
            }
            String normalizedWord = normalize(word);
            if (!vowelInsensitiveMap.containsKey(normalizedWord)) {
                vowelInsensitiveMap.put(normalizedWord, word);
            }
        }
        String[] answers = new String[queries.length];
        for (int i = 0; i < queries.length; i++) {
            String query = queries[i];
            if (exactMatchSet.contains(query)) {
                answers[i] = query;
                continue;
            }
            String lowerCaseQuery = query.toLowerCase();
            if (caseInsensitiveMap.containsKey(lowerCaseQuery)) {
                answers[i] = caseInsensitiveMap.get(lowerCaseQuery);
                continue;
            }
            String normalizedQuery = normalize(query);
            if (vowelInsensitiveMap.containsKey(normalizedQuery)) {
                answers[i] = vowelInsensitiveMap.get(normalizedQuery);
                continue;
            }
            answers[i] = "";
        }
        return answers;
    }
}