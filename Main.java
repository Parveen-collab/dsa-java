// // To solve the Two Sum problem efficiently, you should study the following topics in order.
// //1. Array
// //2. Time Complexity
// //3. Hash Tables / HashMap
// //4. Complement Concept
// //5. Single Pass Algorithm
// //6. Java Collections
// //7. Dry Run / Tracing


// // ## Problems to Solve Before Two Sum
// // 1. Reverse Integer
// // 2. Palindrome Number
// // 3. Linear Search
// // 4. Contains Duplicate
// // 5. Find Maximum Element
// // 6. Find Minimum Element
// // 7. Running Sum of 1D Array


// Approach 1: Brute Force (O(n²))
// Idea = Check every possible pair of numbers.

// Algorithm
// Start from the first element.
// Compare it with every element after it.
// If their sum equals the target, return their indices.

// class Solution {
//     public int[] twoSum(int[] nums, int target) {

//         for (int i = 0; i < nums.length; i++) { // Bottleneck

//             for (int j = i + 1; j < nums.length; j++) {

//                 if (nums[i] + nums[j] == target) {
//                     return new int[]{i, j};
//                 }

//             }

//         }

//         return new int[]{};
//     }
// }

// Time Complexity = O(n²)
// Space Complexity = O(1)

// Approach 2: HashMap (Optimal - O(n))
// Intuition
// For every number:

// current = nums[i]

// We need another number such that:
// current + other = target

// So,
// other = target - current

// This other value is called the complement.
// Instead of searching the entire array for the complement every time, store previously seen numbers in a HashMap.

import java.util.Arrays;
import java.util.HashMap;

class Solution {

    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}


// Trying to Test
public class Main {

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] answer = solution.twoSum(nums, target);

        System.out.println(Arrays.toString(answer));
    }
}