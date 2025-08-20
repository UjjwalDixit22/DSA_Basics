package com.Ujjwal.StacksAndQueues;

import java.util.Stack;

public class CustomStack {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;  //static as all objects of CustomStack , private as i don't want to change it directly final as i don't want to change myself also.
    int ptr = -1;
    public CustomStack(){
        this(DEFAULT_SIZE);
    }
    public CustomStack(int size) {
        this.data = new int[size];
    }
    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is Full");
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }
    public int pop() throws StackException {
        if(isEmpty()){
            throw new StackException("Cannot pop stack is empty!!");
        }
        int removed = data[ptr];
         ptr--;
         return removed;
//         return data[ptr--];
    }
    public int peek() throws StackException {
        if(isEmpty()){
            throw new StackException("Cannot peek stack is empty!!");
        }
        return data[ptr];
    }
    public boolean isFull() {
        return  ptr == data.length-1; //ptr at last index
    }
    public boolean isEmpty() {
        return  ptr == -1; //ptr at last index
    }

}
