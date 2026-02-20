package ProblemSolving;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * Queue Rearrangement and manipulation problems.
 * 
 * Demonstrates:
 * 1. Reversing a Queue using Stack
 * 2. Interleaving first and second halves
 * 3. Queue manipulation patterns
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class RearrangeQueue {

    /**
     * Reverses a queue using a stack.
     * 
     * @param queue the queue to reverse
     */
    public static void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();
        
        // Push all elements from queue to stack
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        
        // Pop all elements from stack back to queue
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
    }

    /**
     * Interleaves first and second half of a queue.
     * Example: [1, 2, 3, 4, 5, 6] -> [1, 4, 2, 5, 3, 6]
     * 
     * @param queue the queue to rearrange
     */
    public static void interleaveQueue(Queue<Integer> queue) {
        int size = queue.size();
        Stack<Integer> stack = new Stack<>();
        
        // Push first half to stack
        for (int i = 0; i < size / 2; i++) {
            stack.push(queue.poll());
        }
        
        // Pop from stack and enqueue
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
        
        // Move first half elements to end
        for (int i = 0; i < size / 2; i++) {
            queue.offer(queue.poll());
        }
    }

    /**
     * Prints all elements in the queue without modifying it.
     * 
     * @param queue the queue to print
     */
    public static void printQueue(Queue<Integer> queue) {
        Queue<Integer> temp = new LinkedList<>(queue);
        while (!temp.isEmpty()) {
            System.out.print(temp.poll() + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Test reverse queue
        Queue<Integer> queue1 = new LinkedList<>();
        for (int i = 1; i <= 5; i++) {
            queue1.offer(i);
        }
        
        System.out.println("Original Queue: ");
        printQueue(queue1);
        
        reverseQueue(queue1);
        System.out.println("After Reversing: ");
        printQueue(queue1);
        
        // Test interleave queue
        Queue<Integer> queue2 = new LinkedList<>();
        for (int i = 1; i <= 6; i++) {
            queue2.offer(i);
        }
        
        System.out.println("\nOriginal Queue: ");
        printQueue(queue2);
        
        interleaveQueue(queue2);
        System.out.println("After Interleaving: ");
        printQueue(queue2);
    }
}
