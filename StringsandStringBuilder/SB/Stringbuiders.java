package com.Ujjwal.StringsandStringBuilder.SB;

import java.util.Arrays;

public class Stringbuiders {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            char ch = (char)('a'+i);
            sb.append(ch);//mutable
        }
        System.out.println(sb.toString());
        int[] num = {1,21,3,5,44,321};
        Arrays.sort(num);
        System.out.println(Arrays.toString(num));
    }
}
