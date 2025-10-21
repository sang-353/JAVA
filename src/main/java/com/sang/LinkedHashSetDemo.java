package com.sang;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        LinkedHashSet<Student> lhs = new LinkedHashSet<>();

        Student s1 = new Student("zhangsan", 18);
        Student s2 = new Student("lisi", 19);
        Student s3 = new Student("wangwu", 20);

        lhs.add(s1);
        lhs.add(s2);
        lhs.add(s3);

        System.out.println(lhs);
    }
}
