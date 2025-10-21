package com.sang.genericity;

public class generDemo1 {
    public static void main(String[] args) {

        MyArrayList<Integer> integers = new MyArrayList<>();
        integers.add(1);
        integers.add(2);
        int a = integers.get(1);
        //System.out.println(a);
        System.out.println(integers);


    }
}
