package com.sachin.util;

import java.util.*;

public class TopicMapper {

    private static final Map<String, String> MAP = new HashMap<>();

    static {

        MAP.put("Array", "Arrays");
        MAP.put("String", "Strings");
        MAP.put("Hash Table", "Hashing");
        MAP.put("Math", "Math");
        MAP.put("Bit Manipulation", "BitManipulation");
        MAP.put("Binary Search", "BinarySearch");
        MAP.put("Sorting", "Sorting");
        MAP.put("Prefix Sum", "PrefixSum");
        MAP.put("Two Pointers", "TwoPointers");
        MAP.put("Sliding Window", "SlidingWindow");
        MAP.put("Greedy", "Greedy");

        MAP.put("Linked List", "LinkedList");
        MAP.put("Stack", "Stack");
        MAP.put("Queue", "Queue");
        MAP.put("Deque", "Deque");
        MAP.put("Monotonic Stack", "MonotonicStack");
        MAP.put("Monotonic Queue", "MonotonicQueue");

        MAP.put("Tree", "Trees");
        MAP.put("Binary Search Tree", "BinarySearchTree");
        MAP.put("Heap", "Heap");
        MAP.put("Priority Queue", "Heap");
        MAP.put("Trie", "Trie");
        MAP.put("Segment Tree", "SegmentTree");
        MAP.put("Binary Indexed Tree", "FenwickTree");

        MAP.put("Graph", "Graph");
        MAP.put("Depth-First Search", "DFS");
        MAP.put("Breadth-First Search", "BFS");
        MAP.put("Topological Sort", "TopologicalSort");
        MAP.put("Union Find", "UnionFind");
        MAP.put("Shortest Path", "ShortestPath");
        MAP.put("Minimum Spanning Tree", "MinimumSpanningTree");

        MAP.put("Dynamic Programming", "DynamicProgramming");
        MAP.put("Backtracking", "Backtracking");
        MAP.put("Recursion", "Recursion");
        MAP.put("Divide and Conquer", "DivideAndConquer");

        MAP.put("Matrix", "Matrix");
        MAP.put("Simulation", "Simulation");
        MAP.put("Geometry", "Geometry");

        MAP.put("Design", "Design");
        MAP.put("Database", "Database");
        MAP.put("Concurrency", "Concurrency");
        MAP.put("Shell", "Shell");
        MAP.put("Interactive", "Interactive");
    }

    public static List<String> mapTopics(List<String> leetCodeTags) {

        Set<String> result = new LinkedHashSet<>();

        for (String tag : leetCodeTags) {

            String mapped = MAP.get(tag);

            if (mapped != null) {
                result.add(mapped);
            }
        }

        if (result.isEmpty()) {
            result.add("Misc");
        }

        return new ArrayList<>(result);
    }
}