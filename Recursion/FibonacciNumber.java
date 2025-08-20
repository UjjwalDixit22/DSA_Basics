package com.Ujjwal.Recursion;
//ANy recursive function if written in formula it is recurrence relation. f(n) = f(n-1) + f(n-2)
//bigger problem into smaller cases
//the cases that are given are base cases.      n(0)=0 and n(1)=1
public class FibonacciNumber {
    public static void main(String[] args) {
        int ans = fibo(6);
        System.out.println(ans);
    }
    static int fibo(int n){
       if(n<2){
           return n;
       }
        return fibo(n-1)+fibo(n-2);
    }
}
