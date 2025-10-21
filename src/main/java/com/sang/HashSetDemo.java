package com.sang;

import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        //若集合中存储自定义对象必须重写hashCode和equals方法

        Student s1 = new Student("zhangsan",23);
        Student s2 = new Student("lisi", 21);
        Student s3 = new Student("zhangsan", 23);


        HashSet<Student> hs = new HashSet<>();

        hs.add(s1);
        hs.add(s2);
        hs.add(s3);
        System.out.println(hs);

    }
}
