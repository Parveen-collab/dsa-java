// // To solve the Two Sum problem efficiently, you should study the following topics in order.

// //1. Array
// First way of defining Array
// import java.util.*;
// public class Arrays {
//     public static void main(String args[]) {

//         int[] marks = new int[3]; //defining array
//         int marks[] = new int[3]; //defining array

//         //assigning values to the array
//         marks[0] = 97; // phy
//         marks[1] = 98; // chem
//         marks[2] = 95; // eng

//         //printing values of the array
//         System.out.println(marks[0]);
//         System.out.println(marks[1]);
//         System.out.println(marks[2]);

//         //printing values of the array by loop
//         for (int i = 0; i < 3; i++) {
//             System.out.println(marks[i]);
//         }

//     }
// }

// Second way of defining Array
import java.util.*;
public class Arrays {
    public static void main(String args[]) {

        //taking input from the user
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        //defining array
        int numbers[] = new int[size];

        // adding Input into the array
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        // Output
        for (int i = 0; i < size; i++) {
            System.out.println(numbers[i]);
        }

        sc.close();
    }
}

// Advantages of Arrays
// Fast element access (O(1)).
// Easy to traverse.
// Memory efficient for fixed-size collections.
// Stores related data together.

// Disadvantages of Arrays
// Fixed size.
// Insertion and deletion are costly (O(n)).
// Can store only one data type.
// Memory may be wasted if the allocated size is larger than needed.

// Property	                         Description
// Fixed Size	                     Size cannot change after creation
// Homogeneous	                     Stores one data type only
// Zero-Based Index	                 First index is 0
// Random Access	                 Access by index in O(1) time
// Contiguous Memory	             Elements stored sequentially
// Default Values	                 Automatically initialized = 0, 0.0, false, null, '\u0000'
// length Property	                 Returns array size
// Multidimensional	                 Supports 2D and higher dimensions
// Objects	                         Arrays are objects in Java
// Traversable	                     Can use for and for-each loops
// #############################################################################################################


// 2D Array
// import java.util.*;
// public class TwoDArrays {
//     public static void main(String args[]) {

//         //taking input from the user
//         Scanner sc = new Scanner(System.in);
//         int rows = sc.nextInt();
//         int cols = sc.nextInt();

//         //defining 2D array
//         int[][] numbers = new int[rows][cols];

//         // Input
//         // Rows
//         for (int i = 0; i < rows; i++) {
//             // Columns
//             for (int j = 0; j < cols; j++) {
//                 numbers[i][j] = sc.nextInt();
//             }
//         }

//         // Output
//         for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < cols; j++) {
//                 System.out.print(numbers[i][j] + " ");
//             }
//             System.out.println();
//         }

//         sc.close();
//     }
// }
// #############################################################################################################
// #############################################################################################################

// //2. Time Complexity

// //3. Hash Tables / HashMap
// //4. Complement Concept
// //5. Single Pass Algorithm
// //6. Java Collections
// //7. Dry Run / Tracing

// ## Problems to Solve Before Two Sum
// 1. Reverse Integer
// 2. Palindrome Number
// 3. Linear Search
// 4. Contains Duplicate
// 5. Find Maximum Element
// 6. Find Minimum Element
// 7. Running Sum of 1D Array
// Take an array as input from the user, Search for the give number x and print the index at whcih it occurs.
// Take a matrix as an input from the user. Search for a given number x and print the indices at which it occurs.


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
// import java.util.Arrays;
// import java.util.HashMap;
// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         HashMap<Integer, Integer> map = new HashMap<>();
//         for (int i = 0; i < nums.length; i++) {
//             int complement = target - nums[i];
//             if (map.containsKey(complement)) {
//                 return new int[]{map.get(complement), i};
//             }
//             map.put(nums[i], i);
//         }
//         return new int[]{};
//     }
// }
// // Trying to Test
// public class Main {
//     public static void main(String[] args) {
//         Solution solution = new Solution();
//         int[] nums = {2, 7, 11, 15};
//         int target = 9;
//         int[] answer = solution.twoSum(nums, target);
//         System.out.println(Arrays.toString(answer));
//     }
// }
