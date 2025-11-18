import java.util.*;

public class StacksQueuesDequesDemo {
    public static void main(String[] args) {
        // Stack (prefer ArrayDeque over Stack)
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1); stack.push(2); stack.push(3);
        System.out.println("stack pop=" + stack.pop());

        // Queue
        Queue<String> q = new ArrayDeque<>();
        q.add("a"); q.add("b");
        System.out.println("queue poll=" + q.poll());

        // Deque for sliding window max (toy)
        int[] a = {1,3,-1,-3,5,3,6,7}; int k=3;
        Deque<Integer> dq = new ArrayDeque<>();
        List<Integer> out = new ArrayList<>();
        for (int i=0;i<a.length;i++) {
            while(!dq.isEmpty() && dq.peekFirst() <= i-k) dq.removeFirst();
            while(!dq.isEmpty() && a[dq.peekLast()] <= a[i]) dq.removeLast();
            dq.addLast(i);
            if (i >= k-1) out.add(a[dq.peekFirst()]);
        }
        System.out.println("windowMax=" + out);
    }
}
