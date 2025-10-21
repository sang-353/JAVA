package com.sang;

public class String方法 {
    public static void main(String[] args) {
        /*String方法
        1. boolean equals (比较字符串)
        2. boolean equalsIgnoreCase(忽略大小写比较)
        3. char charAt(int index) (按照索引返回字符)
        4. int length()
         */


        String s1 = "abc";
        String s2 = "ABC";
        //==号比较，基本数据类型的比数据值，引用数据类型的比地址值
        System.out.println(s1 == s2);
        //比较字符串对象中的内容是否相等
        System.out.println(s1.equalsIgnoreCase(s2));
        System.out.println(s1.length());
        char ch = s1.charAt(0);
        System.out.println(ch);
    }
}
