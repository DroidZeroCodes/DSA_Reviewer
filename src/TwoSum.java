import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    static int[] twoSum(int[] nums, int target){
        //Initialize the hashmap to record the checked values;
        HashMap<Integer,Integer> map = new HashMap<>();
        //Create a for loop that iterates through all the elements in nums array
        for (int i = 0; i < nums.length; i++) {
            //Inside the for loop
            //Get the current value from the array
            int curr = nums[i];
            //Compute for the complement
            int complement = target - curr;
            //Check if the complement is in the map
            if (map.containsKey(complement)){
                //If in the map
                //Return the current index and the index of the complement
                return new int[]{map.get(complement),i};
            }
            //Put the current value in the map
            map.put(curr,i);
            //Increase the current index
        }

        return  null;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{7, 6, 5, 7, 4, 3, 5, 9}, 14)));
    }
}
