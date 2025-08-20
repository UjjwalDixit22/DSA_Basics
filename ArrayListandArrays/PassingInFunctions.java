package com.Ujjwal.ArrayListandArrays;

import  java.util.Arrays;
public class PassingInFunctions {
    public static void main(String[] args) {
        int nums[] = {3,4,5,12,15};
        System.out.println(Arrays.toString(nums));
        change(nums);
        System.out.print(Arrays.toString(nums));
    }
    static void change(int nums[]){
        nums[1] = 345;
    }
}
