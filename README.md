
## 7 Step Approach to any DSA Problem
Step1 = Understand the problem
Step2 = Devise a problem
Step3 = Breakdown the problem if possible
Step4 = Write Pseudo code
Step5 = Implement the solution that you have planned in above 4 steps
Step6 = Testing and Debugging
Step7 = Optimize and Review

## Step1 = Understand the problem

## Step2 = Devise a problem
In this, find all edge cases, understand the constraints, find out that which Data Structure will suit this problem, find out that which ALgorithm will suit this problem and find Brutte Force Strategy to solve it.
## How to find edge cases?
1. Read the Constraints = you can find many edge cases by understanding the constraints of the given problem
2. Think About Input Categories = Think about size, values, duplicates and position of the Inputs.
3. Read the Problem Statement Carefully
4. Ask "What Could Break My Code?"
5. Dry Run Your Algorithm
## For example
## Arrays: 
size, duplicates, ordering, value ranges.
## Strings: 
empty string, one character, repeated characters, spaces, uppercase/lowercase.
## Linked Lists: 
empty list, one node, two nodes, cycle/no cycle.
## Trees: 
empty tree, single node, skewed tree, balanced tree
**When you first start solving problems, you'll probably miss many edge cases—and that's completely normal.After solving dozens of array problems, you'll start recognizing patterns automatically.**
## How to decide suitable Algorithm?
1. Understand the Input = Is it an array? A string? A linked list? A tree? A graph?
2. Understand What You Need to Find = One element? Two elements? A subarray? The maximum? The minimum? The shortest path? All combinations?
3. Notice the Constraints = Can I avoid checking every pair?
4. Look for Keywords = Certain words strongly suggest certain techniques.
**Keyword in Problem	Usually Think About**
Find quickly	    HashMap / HashSet
Pair with target	HashMap, Two Pointers (if sorted)
Sorted array	    Binary Search, Two Pointers
Contiguous subarray	Sliding Window, Prefix Sum
K largest/smallest	Heap
Frequency	        HashMap
Parentheses	        Stack
Next greater	    Monotonic Stack
Shortest path	    BFS, Dijkstra
Connected componentsDFS/BFS
Optimize choices	Dynamic Programming

5. Try the Brute Force First then ask how can i optimize it?
6. Ask What Information Would Help
**Don't try to memorize hundreds of algorithms. Instead, learn the major patterns. Most coding interview problems are variations of these:**

Arrays
HashMap / HashSet
Two Pointers
Sliding Window
Binary Search
Stack
Queue
Linked List
Trees (DFS/BFS)
Graphs
Heap (Priority Queue)
Backtracking
Dynamic Programming

**Once you recognize these patterns, choosing the right algorithm becomes much more intuitive because you'll match the problem's characteristics to a familiar technique rather than guessing.**

## How to decide the Data Structure?
1. Identify the Operations = Every problem mainly involves one or more of these operations:
Search
Insert
Delete
Access by index
Count frequency
Maintain order
Retrieve minimum/maximum
Traverse level by level
Reverse order
Once you know the operations, the data structure often becomes obvious.
2. Match the Operation to a Data Structure
If you need to...	        Use...	                         Why?
Access by index	            Array	                         O(1) indexing
Fast search by value	    HashMap / HashSet	             Average O(1) lookup
Count frequencies	        HashMap	                         Stores value → count
Keep elements unique	    HashSet	                         No duplicates
Insert/remove at both ends	Deque	                         Efficient front and back operations
First In, First Out	        Queue	                         FIFO behavior
Last In, First Out	        Stack	                         LIFO behavior
Always get smallest/largest	Heap (Priority Queue) Efficient min/max retrieval
Sorted search	            Binary Search on a sorted array	O(log n) search
Hierarchical data	        Tree	                         Parent-child relationships
Connected nodes	            Graph	                         Represents relationships


## Step3 = Breakdown the problem if possible
## Step4 = Write Pseudo code
## Step5 = Implement the solution that you have planned in above 4 steps

## Step6 = Testing and Debugging
In this, check your syntax errors, verify logic and check whether any edge cases are missing or not

## Step7 = Optimize and Review