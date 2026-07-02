package com.sachin.util;

import java.util.HashMap;
import java.util.Map;

public class TopicMapper {

    private static final Map<String, String> MAP = new HashMap<>();

    static {

        MAP.put("Array", "Arrays");
        MAP.put("Matrix", "Matrix");
        MAP.put("Graph", "Graph");
        MAP.put("Tree", "Trees");
        MAP.put("Binary Search", "BinarySearch");
        MAP.put("Dynamic Programming", "DP");
        MAP.put("Greedy", "Greedy");
        MAP.put("Trie", "Trie");
        MAP.put("Heap", "Heap");
        MAP.put("Backtracking", "Backtracking");
        MAP.put("Sliding Window", "SlidingWindow");
        MAP.put("Two Pointers", "TwoPointers");
        MAP.put("Bit Manipulation", "BitManipulation");
        MAP.put("Math", "Math");
        MAP.put("Linked List", "LinkedList");
        MAP.put("Queue", "Queue");
        MAP.put("Stack", "Stack");
    }

    public static String map(String topic) {
        return MAP.getOrDefault(topic, "Misc");
    }
}