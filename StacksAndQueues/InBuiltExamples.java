package com.Ujjwal.StacksAndQueues;

import java.util.*;

public class InBuiltExamples {

    public static void main(String[] args) {
//        Stack<Integer> stack = new Stack<>();
//        stack.push(34);
//        stack.push(45);
//        stack.push(2);
//        stack.push(9);
//        stack.push(18);
//        System.out.println(stack.pop());
//        System.out.println(stack.pop());
//        System.out.println(stack.pop());
//        System.out.println(stack.pop());
//        System.out.println(stack.pop());


//        Queue<Integer> queue = new LinkedList<>();
//        queue.add(3);
//        queue.add(6);
//        queue.add(19);
//        queue.add(1);
//        System.out.println(queue.peek());
//        System.out.println(queue.remove());
//        System.out.println(queue.remove());
//        System.out.println(queue.poll());


        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(54);
        deque.remove();
        deque.addFirst(89);
        System.out.println(deque);

    }
}
//Usage -> when you have to store value so far to use it later on (BinaryTreeTraversal,BFS,DFS,Recursion code to iterative code).
//Deque(DoublyEndedQueue)(Deck) -> You can insert and remove from both the sides.