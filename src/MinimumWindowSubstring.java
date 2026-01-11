import java.util.HashMap;

public class MinimumWindowSubstring {
    //Create the function that accepts two String params
    public static int minWindow(String s, String t) {
        //Initialize need map based on the given args
        HashMap<Character, Integer> need = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            need.put(t.charAt(i), need.getOrDefault(t.charAt(i), 0) + 1);
        }

        //Initialize an empty window map
        HashMap<Character, Integer> window = new HashMap<>();

        //Initialize the required to the size of the need map and have to 0
        int req = need.size();

        //Initialize the left and right indices, and have to 0, and min length to a large number
        int left = 0;
        int have = 0;
        int minLen = Integer.MAX_VALUE;

        //Create a right loop that covers all chars in the string
        for (int right = 0; right < s.length(); right++) {
            //Inside the loop
            //Get the value of right char
            char r = s.charAt(right);
            //Add the count in the window
            window.put(r, window.getOrDefault(r, 0) + 1);
            //If that value is needed and the required count for the char has been reached, then increase have
            if (need.containsKey(r) && window.get(r).equals(need.get(r))) have++;
            //Then create a loop that repeats when have == required (a valid window)
            while (have == req){
                //Record the minimum length
                minLen = Math.min(minLen, right - left + 1);
                //Get the value of the left
                char l = s.charAt(left);
                //Decrease the window count of the left
                window.put(l, window.getOrDefault(l, 0) - 1);
                //If the left value is needed and window count fell below need then decrease the have
                if (need.containsKey(l) && (window.getOrDefault(l, 0) < need.get(l))) have--;
                //increase the left index
                left++;
            }
            //Increase the right
        }

        //Return the min length;
        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }

    //For this problem its much better to look from right to left when a duplicate required char exists
    //The left side should be shrinking until we get the smallest valid window possible.
    public static void main(String[] args) {
        System.out.println(minWindow("AOOBDBADECODEBANC", "ADB"));
    }
}
