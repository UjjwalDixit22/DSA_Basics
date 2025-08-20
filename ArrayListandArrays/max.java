package com.Ujjwal.ArrayListandArrays;

public class max {
    public static void main(String[] args) {
        int[] arr = {1,23,4,9,7,8};
//        System.out.print(Ujjwal.max(arr));
        System.out.println(maxInRange(arr,2,3));
    }

    static  int maxInRange (int[] arr ,int start , int end){
//        edge cases
        if(arr == null){
            return -1;
        }
        if(end>start){
            return -1;
        }
        int maxVal = arr[0];
        for (int i = start; i <= end; i++) {
            if(arr[i]>maxVal){
                maxVal = arr[i];
            }
        }
        return maxVal;

//    static  int Ujjwal.max (int[] arr){
//        int maxVal = arr[0];
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i]>maxVal){
//                maxVal = arr[i];
//            }
//        }
//        return maxVal;
    }
}
