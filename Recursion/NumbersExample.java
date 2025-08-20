package com.Ujjwal.Recursion;
//Recursion is function calling another function
//if you are calling a function again and again , you can treat it as a separate call in the stack.
//you can convert recursion sol into iteration and vice versa.
public class NumbersExample {
    public static void main(String[] args) {
//        Write a function that take in a number and prints it.
//        print first 5 numbers. n=5 -> 1 2 3 4 5
        print(1);
    }
    static void print(int n) {              //Recursive code
        if(n==5){                       //base case
            System.out.println(n);
            return;
        }
        System.out.println(n);
        print(n+1);//recursive call ->Tail recursion
    }
//        static void print2(int n){
//            System.out.println(n);
//            print3(3);
//    }
//        static  void print3(int n){
//            System.out.println(n);
//        }
}
