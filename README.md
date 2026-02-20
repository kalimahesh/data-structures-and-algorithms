# DataStructure-Algo-Java

A comprehensive Java project containing LeetCode solutions and data structure algorithm implementations. This standalone project includes solutions for various coding interview problems with detailed documentation.

**Author:** Yamini  
**Java Version:** Java 8+  
**Project Type:** Educational / Interview Preparation

---

## 🚀 Quick Start

### Prerequisites
- Java 8 or higher installed
- Command line / Terminal access

### On Windows

```bash
# Compile all Java files
compile.bat

# Run a specific class
run.bat package.ClassName

# Examples:
run.bat leetcode.TwoSum
run.bat ProblemSolving.Palindrome
run.bat ProblemSolving.tree.BinaryTreeHeight
```

### On macOS/Linux

```bash
# Make scripts executable (first time only)
chmod +x compile.sh run.sh

# Compile all Java files
./compile.sh

# Run a specific class
./run.sh package.ClassName

# Examples:
./run.sh leetcode.TwoSum
./run.sh ProblemSolving.Palindrome
./run.sh ProblemSolving.tree.BinaryTreeHeight
```

---

## 📁 Project Structure

```
DataStructure-Algo-Java/
├── src/
│   ├── leetcode/              # LeetCode problems
│   │   ├── stack/             # Stack-based problems
│   │   │   ├── ValidParenthesis.java
│   │   │   ├── SimplifyPath.java
│   │   │   ├── ReorderLinkedList.java
│   │   │   └── ListNode.java
│   │   ├── TwoSum.java
│   │   ├── BinarySearch.java
│   │   ├── BinaryPractice.java
│   │   ├── InsertPosition.java
│   │   ├── SearchInsertPosition.java
│   │   ├── SingleNumber.java
│   │   ├── RemoveDuplicates.java
│   │   ├── MaxDepth.java
│   │   ├── MinDepth.java
│   │   ├── PathSum.java
│   │   ├── Palindrome.java
│   │   ├── LengthOfLongestSubstring.java
│   │   ├── PrefixSum.java
│   │   ├── Integerreverse.java
│   │   ├── MergeArrays.java
│   │   ├── PrintOccurence.java
│   │   ├── PrintCharOccurence.java
│   │   ├── PrintCharOccurence1.java
│   │   ├── Square.java
│   │   ├── Test.java
│   │   ├── Practice.java
│   │   ├── PracticeSingleNumber.java
│   │   ├── TreeNode.java
│   │   └── TreeNode1.java
│   │
│   └── ProblemSolving/        # Algorithm implementations
│       ├── tree/              # Tree algorithms
│       │   ├── BinaryTreeHeight.java
│       │   └── BinaryTreeMaxPathSum.java
│       ├── Palindrome.java
│       ├── TwoPointers.java
│       ├── SlidingWindow.java
│       ├── MonotonicStack.java
│       ├── TopKElements.java
│       ├── KadaneAlgorithm.java
│       ├── CircularMaxSum.java
│       ├── ProductExceptSelf.java
│       ├── ReverseLinkedList.java
│       ├── FastAndSlowPointers.java
│       ├── JosephusProblem.java
│       ├── HeightOfTree.java
│       ├── LevelOrderTraversal.java
│       ├── TargetSumCombinations.java
│       ├── RemoveDuplicatesFromSortedArray.java
│       ├── MaxCommonNumberInRange.java
│       ├── RearrangeQueue.java
│       └── README.md (detailed docs)
│
├── bin/                       # Compiled classes (auto-generated)
├── compile.bat               # Windows compilation script
├── compile.sh                # Unix compilation script
├── run.bat                   # Windows execution script
├── run.sh                    # Unix execution script
└── README.md                 # This file
```

---

## 📚 LeetCode Solutions (leetcode package)

### Array & String
| Problem | Class | Difficulty | Topics |
|---------|-------|-----------|--------|
| TwoSum | `TwoSum.java` | Easy | Array, Hash Map |
| Remove Duplicates | `RemoveDuplicates.java` | Easy | Array, Two Pointers |
| Search Insert Position | `SearchInsertPosition.java` | Easy | Binary Search, Array |
| Merge Sorted Arrays | `MergeArrays.java` | Easy | Array, Two Pointers |
| Valid Parenthesis | `stack/ValidParenthesis.java` | Easy | Stack, String |
| Simplify Path | `stack/SimplifyPath.java` | Medium | Stack, String |
| Longest Substring Without Repeating | `LengthOfLongestSubstring.java` | Medium | Sliding Window, Hash Map |

### Tree Problems
| Problem | Class | Difficulty | Topics |
|---------|-------|-----------|--------|
| Maximum Depth of Binary Tree | `MaxDepth.java` | Easy | DFS, Tree |
| Minimum Depth of Binary Tree | `MinDepth.java` | Easy | DFS, Tree |
| Path Sum | `PathSum.java` | Medium | DFS, Tree |

### String & Character Problems
| Problem | Class | Difficulty | Topics |
|---------|-------|-----------|--------|
| Valid Palindrome | `Palindrome.java` | Easy | Two Pointers, String |
| Longest Common Prefix | `PrintOccurence.java` | Easy | String |
| Character Occurrence | `PrintCharOccurence.java` | Easy | Hash Map |
| Integer Reverse | `Integerreverse.java` | Easy | Math |

### Binary Search
| Problem | Class | Difficulty | Topics |
|---------|-------|-----------|--------|
| Binary Search | `BinarySearch.java` | Easy | Binary Search |
| Binary Search Practice | `BinaryPractice.java` | Easy | Binary Search |
| Insert Position | `InsertPosition.java` | Easy | Binary Search |

---

## 🧮 Problem Solving Algorithms (ProblemSolving package)

### Core Algorithms

#### **Two Pointers Strategy**
- **Class:** `TwoPointers.java`
- **Techniques:**
  - Move Zeroes
  - Max Area Container (Brute Force + Optimized)
- **Concepts:** Finding pairs, reversing, removing duplicates

#### **Sliding Window**
- **Class:** `SlidingWindow.java`
- **Problems:**
  - Max Average of Subarray of Size K
  - Longest Substring Without Repeating Characters
- **Time Complexity:** O(n) instead of O(n²)

#### **Stack Algorithms**
- **Class:** `MonotonicStack.java`
- **Problems:**
  - Next Greater Element
  - Daily Temperatures
- **Use Case:** Finding next/previous greater/smaller element

#### **Priority Queue / Heap**
- **Class:** `TopKElements.java`
- **Problems:**
  - K Largest Elements (3 approaches)
  - Top K Frequent Elements
  - K Closest Points to Origin
- **Approaches:** Sorting, Max Heap, Min Heap

#### **Dynamic Programming**
- **Class:** `KadaneAlgorithm.java`
- **Problem:** Maximum Subarray Sum
- **Time Complexity:** O(n), Space: O(1)
- **Applications:** Stock trading, revenue maximization

#### **Extended DP Problems**
- **Class:** `CircularMaxSum.java`
- **Problem:** Maximum Subarray Sum in Circular Array
- **Technique:** Combine Kadane's with min subarray sum

#### **Array Manipulation**
- **Class:** `ProductExceptSelf.java`
- **Problem:** Product of Array Except Self
- **Constraint:** No division operator
- **Time:** O(n), Space: O(1) excluding output

#### **Linked List Algorithms**
- **Class:** `ReverseLinkedList.java`
- **Operations:** Reverse single/doubly linked lists

#### **Fast & Slow Pointers**
- **Class:** `FastAndSlowPointers.java`
- **Problems:**
  - Linked List Cycle Detection
  - Find Middle of Linked List
  - Happy Number
- **Use Case:** Cycle detection, finding middle element

#### **Recursion & Backtracking**
- **Class:** `TargetSumCombinations.java`
- **Problem:** Find all combinations that sum to target
- **Technique:** Backtracking with memoization

#### **Tree Traversal**
- **Class:** `LevelOrderTraversal.java`
- **Technique:** BFS using Queue
- **Output:** Level-order tree traversal

#### **Tree Problems**
- **BinaryTreeHeight.java** - Height calculation (nodes vs edges)
- **BinaryTreeMaxPathSum.java** - Maximum path sum in binary tree

#### **Classic Problems**
- **JosephusProblem.java** - Elimination game using modular arithmetic
- **HeightOfTree.java** - Recursive tree height calculation

#### **Complete Implementation Problems**
- **RemoveDuplicatesFromSortedArray.java** - Remove duplicates in-place
- **MaxCommonNumberInRange.java** - GCD and number range problems
- **RearrangeQueue.java** - Queue manipulation algorithms

---

## 🎯 Algorithm Complexity Reference

| Algorithm | Time | Space | Best For |
|-----------|------|-------|----------|
| Two Pointers | O(n) | O(1) | Sorted arrays, pairs |
| Sliding Window | O(n) | O(k) | Subarray problems |
| Kadane's | O(n) | O(1) | Max subarray sum |
| Binary Search | O(log n) | O(1) | Sorted data |
| Monotonic Stack | O(n) | O(n) | Next greater element |
| Top K (Min Heap) | O(n log k) | O(k) | K largest elements |
| DFS/BFS Tree | O(n) | O(h) | Tree traversal |
| Fast/Slow Pointer | O(n) | O(1) | Cycle detection |

---

## 🔧 How to Run

### Step 1: Compile the Project
```bash
# Windows
compile.bat

# macOS/Linux
./compile.sh
```

### Step 2: Run a Specific Class
```bash
# Basic format
run.bat package.ClassName          # Windows
./run.sh package.ClassName         # Unix

# Examples
run.bat leetcode.TwoSum
run.bat leetcode.MaxDepth
run.bat ProblemSolving.Palindrome
run.bat ProblemSolving.KadaneAlgorithm
run.bat ProblemSolving.tree.BinaryTreeHeight
run.bat ProblemSolving.tree.BinaryTreeMaxPathSum
```

### Step 3: View Compilation Errors
If compilation fails, check:
```bash
compile_errors.log    # Contains detailed error messages
```

---

## 📖 Class Details

### Key Classes to Study

1. **Palindrome.java** - Two-pointer string validation
2. **BinarySearch.java** - Classic binary search pattern
3. **KadaneAlgorithm.java** - DP approach to max subarray
4. **TopKElements.java** - Multiple heap approaches
5. **FastAndSlowPointers.java** - Cycle detection patterns
6. **BinaryTreeMaxPathSum.java** - Complex tree DFS

---

## 🐛 Testing

Each class with a `main` method can be tested independently:

```bash
# Test TwoSum
run.bat leetcode.TwoSum

# Test Palindrome
run.bat ProblemSolving.Palindrome

# Test Complex Problem
run.bat ProblemSolving.tree.BinaryTreeMaxPathSum
```

---

## 📝 Best Practices Demonstrated

✅ Package organization (leetcode, ProblemSolving)  
✅ Multiple algorithm approaches (brute force → optimized)  
✅ Comments explaining logic  
✅ Main methods for testing  
✅ Clean standalone project structure  
✅ Compilation and execution scripts  

---

## 🔗 Resources

- **LeetCode:** https://leetcode.com
- **GeeksForGeeks:** https://www.geeksforgeeks.org
- **Java 8 Documentation:** https://docs.oracle.com/javase/8/docs/

---

## 📚 Problem Categories

- **Easy:** TwoSum, RemoveDuplicates, ValidParenthesis, Palindrome
- **Medium:** BinaryTreeMaxPathSum, TargetSumCombinations, TopKElements
- **Hard:** FastAndSlowPointers (advanced), CircularMaxSum

---

## ✨ Features

- ✅ Standalone project (no dependencies)
- ✅ Simple compilation and execution scripts
- ✅ Well-organized package structure
- ✅ Multiple algorithm implementations per problem
- ✅ Educational and interview-ready code
- ✅ Works on Windows, macOS, and Linux

---

## 📄 License

This project is created for educational purposes.

---

**Last Updated:** February 2026  
**Java Version Used:** Java 8 (JDK 1.8.0_202)
