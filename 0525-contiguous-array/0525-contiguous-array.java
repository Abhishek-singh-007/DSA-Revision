import java.util.HashMap;
class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); // To handle the case where the whole array is balanced
        int maxLength = 0, count = 0;
        for (int i = 0; i < nums.length; i++) {
            // Increment count for 1 and decrement for 0
            if (nums[i] == 1) {
                count++;
            } else {
                count--;
            }
            // If this count has been seen before
            if (map.containsKey(count)) {
                // Calculate the length of the subarray
                maxLength = Math.max(maxLength, i - map.get(count));
            } else {
                // Store the index of this count
                map.put(count, i);
            }
        }
        return maxLength;
    }
}