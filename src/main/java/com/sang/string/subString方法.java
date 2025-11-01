package com.sang.string;

public class subString方法 {
    public static void main(String[] args) {
        //SubString包头不包围，包左不包右

        String Phone = "13172997844";
        String start = Phone.substring(0,3);
        String end = Phone.substring(7);
        String result = start + "****" + end;
        System.out.println(result);
    }
}
