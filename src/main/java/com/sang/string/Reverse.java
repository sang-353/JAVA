package com.sang.string;

public class Reverse {
    public static void main(String[] args) {
        String str1 = "abc";
        String reversed = reverse(str1);
        System.out.println(reversed);
    }

    public static String reverse(String str){
        String result = "";
        //str.length().forr
        for (int i = str.length() - 1; i >= 0; i--) {
            result = result + str.charAt(i);
        }
        return result;
    }
}
