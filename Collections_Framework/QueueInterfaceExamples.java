package Collections_Framework;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class QueueInterfaceExamples {
    // Queue Interface 3 implimantations are LinkedList, Priority Queue and Deque or ArrayDequeue

    // LinkedList implemantation
    static void LinkedExamples() {
        LinkedList<Integer> q = new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        System.out.println(q);  // [1, 2, 3]
        System.out.println(q.poll());   // 1
        System.out.println(q.peek());   // 2
        System.out.println(q.isEmpty());  // false
        System.out.println(q.size());   // 2
        System.out.println(q);      // [2, 3]
    }

    // Priority Queue implemantation

    // Min priority Queue
    static void minPriorityQueueExamples() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(10);
        pq.offer(5);
        pq.offer(7);
        System.out.println(pq);  // [5, 10, 7]
        System.out.println(pq.peek());   // 5
        System.out.println(pq.poll());   // 5
        System.out.println(pq);      // [7, 10]
        System.out.println(pq.peek());   // 7
        System.out.println(pq.size());   // 2
    }

    // Max priority Queue
    static void maxPriorityQueueExamples() {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.offer(10);
        pq.offer(5);
        pq.offer(7);
        System.out.println(pq);  // [10, 5, 7]
        System.out.println(pq.peek());   // 10
        System.out.println(pq.poll());   // 10
        System.out.println(pq);      // [7, 5]
        System.out.println(pq.peek());   // 7
        System.out.println(pq.size());   // 2
    }

    // Deque Implemantation
    static void DequeExamples() {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(1);
        dq.addFirst(2);
        dq.add(3);
        dq.addLast(4);
        dq.addLast(5);
        dq.add(6);
        System.out.println(dq);                  // [2, 1, 3, 4, 5, 6]
        System.out.println(dq.pollFirst());      // 2
        System.out.println(dq);                  // [1, 3, 4, 5, 6]
        System.out.println(dq.poll());           // 1
        System.out.println(dq);                  // [3, 4, 5, 6]
        System.out.println(dq.pollLast());       // 6
        System.out.println(dq);                  // [3, 4, 5]
        System.out.println(dq.poll());           // 3
        System.out.println(dq);                  // [4, 5]
    }

    public static void main(String[] args) {
        // LinkedExamples();
        // minPriorityQueueExamples();
        // maxPriorityQueueExamples();
        DequeExamples();
    }
}
