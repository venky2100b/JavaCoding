package core;
import java.util.HashSet;
import java.util.Set;

public class LongestSeqOriginial {
    public static int findLongest(int[] nums) {
        if (nums.length == 0) return 0;

        // 1. Add all numbers to a HashSet for O(1) lookups
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        int longest = 0;

        // 2. Iterate through the set to find sequence starts
        for (int num : set) {
            // Check if 'num' is the start of a sequence
            // (i.e., num - 1 is NOT in the set)
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                // 3. Count how long the sequence lasts
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }

                longest = Math.max(longest, currentStreak);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] arr={300,200,979,969,45,46,47,48,1,3,2,4,5,7,6};
        System.out.println("Longest: " + findLongest(arr)); // Output: 4 (1, 2, 3, 4)
    }
}
