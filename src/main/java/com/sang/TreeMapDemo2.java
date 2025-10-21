package com.sang;

import java.util.TreeMap;

public class TreeMapDemo2 {
    public static void main(String[] args) {
        TreeMap<Student,String> tm = new TreeMap<>();

        Student s1 = new Student("白厄",3000);
        Student s2 = new Student("那刻夏",2000);
        Student s3 = new Student("遐蝶",1000);
        Student s4 = new Student("阿格莱雅",2000);
        Student s5 = new Student("海瑟音",1500);

        tm.put(s1,"哀丽密榭");
        tm.put(s2,"神悟树庭");
        tm.put(s3,"哀地利亚");
        tm.put(s4,"奥赫玛");
        tm.put(s5,"海洋");
        System.out.println(tm);

    }
}
