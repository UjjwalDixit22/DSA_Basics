package com.Ujjwal.StringsandStringBuilder.stringss;

import java.util.ArrayList;

public class PrettyPrinting {
    public static void main(String[] args) {
        float num = 10.290f;
//        System.out.printf("Formatted number %.2f",num);
        System.out.print(Math.PI);
        System.out.printf("My name is %s", "Ujjwal");
        System.out.println("a"+"b");
        System.out.println('a'+'b');
        System.out.println((char)('a'+3));
        System.out.println("a"+1);
        System.out.println("Ujjwal"+new ArrayList<>());
        System.out.println("Ujjwal"+ new Integer(56));

//        String ans  = new Integer(47) + new ArrayList<>();//wrong
        String ans  = new Integer(47) +""+ new ArrayList<>();
        System.out.println(ans);
    }
}
