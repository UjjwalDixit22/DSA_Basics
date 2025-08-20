package com.Ujjwal.StringsandStringBuilder.SB;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Methods {
    public static void main(String[] args) {
        String name  = "Ujjwal Dixit";
        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println("            GOlu  ".strip());
        System.out.println(name.indexOf('i'));
        System.out.println(Arrays.toString(name.split("i")));

    }
}
