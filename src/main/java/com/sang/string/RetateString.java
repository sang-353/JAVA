package com.sang.string;

public class RetateString {
    public static void main(String[] args) {
        String str1 = "abcde";
        String str2 = "cdeab";
        boolean result = check(str1, str2);
        System.out.println(result);
    }
    public static boolean check(String str1, String str2) {
        for (int i = 0; i < str1.length(); i++) {
            str1 = retateString(str1);
            if(str1.equals(str2)){
                return true;
            }
        }
        return false;
    }

    //修改字符串类容两种方法
    //1.用subString截取，再拼接
    //2.把字符串变成字符数组（toCharArray），再调整里面的数据，再变回字符串
    public static String retateString(String str) {
        /*1.
        char first = str.charAt(0);
        String end = str.substring(1);
        return end + first;
         */
        //2.
        char[] array = str.toCharArray();
        char first = array[0];
        for (int i = 1; i < array.length; i++) {
            array[i-1] = array[i];
        }
        array[array.length - 1] = first;
        return new String(array);
    }
}
