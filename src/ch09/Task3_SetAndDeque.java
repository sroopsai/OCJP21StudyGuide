package ch09;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

/**
 * Task 3: Set, Queue & Deque (FIFO Queue vs LIFO Stack)
 *
 * Practice syntax for:
 * - HashSet (unordered, hashCode) vs LinkedHashSet (insertion order) vs TreeSet (sorted)
 * - Queue FIFO: add/offer, element/peek, remove/poll
 * - Deque double-ended & LIFO Stack: push/pop/peek, offerFirst/offerLast, pollFirst/pollLast
 */
public class Task3_SetAndDeque {
    public static void main(String[] args) {
        // 1. Compare Set implementations
        Set<Integer> hashSet = new HashSet<>();
        Set<Integer> linkedSet = new LinkedHashSet<>();
        Set<Integer> treeSet = new TreeSet<>();

        for (int n : new int[] {66, 10, 66, 8}) {
            hashSet.add(n);
            linkedSet.add(n);
            treeSet.add(n);
        }
        System.out.println("HashSet (arbitrary):     " + hashSet);
        System.out.println("LinkedHashSet (insert):  " + linkedSet);
        System.out.println("TreeSet (sorted):        " + treeSet);

        // 2. Queue (FIFO)
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(10);
        queue.offer(4);
        System.out.println("Queue poll (front): " + queue.poll()); // 10
        System.out.println("Queue peek (front): " + queue.peek()); // 4

        // 3. Deque as a LIFO Stack (use ArrayDeque!)
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(4);
        System.out.println("Stack peek: " + stack.peek()); // 4
        System.out.println("Stack pop:  " + stack.pop());  // 4
        System.out.println("Stack pop:  " + stack.pop());  // 10
        System.out.println("Stack peek (empty): " + stack.peek()); // null

        // TODO 1: Create a Deque<String> using ArrayDeque, add items with offerFirst and offerLast,
        //         then drain it from the front using pollFirst() inside a while loop.

        // TODO 2: Create an immutable Set with Set.of('c', 'a', 't') and copy it with Set.copyOf(...).

        // TODO 3: In a comment, note which method throws an exception on an empty Queue/Deque
        //         vs which returns null (e.g., remove() vs poll(), element() vs peek()).
    }
}
