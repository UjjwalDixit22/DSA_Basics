package com.Ujjwal.ArrayListandArrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
//        Syntax
        ArrayList<Integer> list = new ArrayList<>(3);
        Scanner in = new Scanner(System.in);
//        list.add(1234);
//        list.add(9234);
//        list.add(12134);
//        list.add(34534);
//        System.out.println(list);
//        System.out.println(list.contains(12134));
//        System.out.println(list.get(0));
//        list.set(0,88);
//        System.out.println(list.get(0));
//        list.remove(3);
//        System.out.println(list);
        //input
        for (int i = 0; i < 5; i++) {
            list.add(in.nextInt());
        }
//        get item at any index
        for (int i = 0; i < 5; i++) {
            System.out.println(list.get(i));
        }
    }
}