package Collection_framework.Queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class ArrayDeque_implemation {
    static void main(String[] args) {
        Queue<Integer> d = new ArrayDeque<>();
        d.offer(30);
        d.offer(15);
        d.offer(7);
        System.out.println(d);
        System.out.println(d.peek());
        System.out.println(d);
        System.out.println(d.poll());
        System.out.println(d);
    }
}