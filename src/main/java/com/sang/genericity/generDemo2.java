package com.sang.genericity;

import java.util.ArrayList;
import java.util.List;

public class generDemo2 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<String>();
        ListUtil.addAll(list1, "a","b", "c", "d");
        System.out.println(list1);
        ArrayList<Integer> list2 = new ArrayList<Integer>();
        ListUtil.addAll(list2, 1,2 ,3, 4);
        System.out.println(list2);
    }
}
