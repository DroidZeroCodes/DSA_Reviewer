import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {
    public static int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxLen = 0;
        Set<Character> seen = new HashSet<>();
        char[] arr = s.toCharArray();

        for (int right = 0; right < arr.length; right++) {
            char current = arr[right];
            while (seen.contains(current)) {
                seen.remove(arr[left]);
                left++;
            }
            seen.add(current);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcd"));
    }
}
