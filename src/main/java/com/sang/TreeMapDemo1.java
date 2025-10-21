package com.sang;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapDemo1 {
    public static void main(String[] args) {

        //默认升序
        //创建集合中传递比较器对象改成降序
        TreeMap<Integer,String> tm = new TreeMap<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });

        tm.put(1, "白厄");
        tm.put(2, "那刻夏");
        tm.put(3, "遐蝶");
        tm.put(4, "阿格莱雅");
        tm.put(5, "海瑟音");
        tm.put(6, "赛飞儿");

        System.out.println(tm);
    }
}
