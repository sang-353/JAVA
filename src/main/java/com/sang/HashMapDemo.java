package com.sang;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {

        //HashMap的键是自定义对象就需要重写hashCode和equals方法，值是自定义对象不需要
        Student s1 = new Student("zhangsan",23);
        Student s2 = new Student("lisi", 21);
        Student s3 = new Student("zhangsan", 23);
        Student s4 = new Student("wangwu", 21);

        HashMap hm = new HashMap();
        hm.put(s1,"江苏");
        hm.put(s2, "上海");
        hm.put(s3, "浙江");
        hm.put(s4, "福建");

        /*Set<Map.Entry<Student, String>> entries= hm.entrySet();
        for(Map.Entry<Student, String> entry:entries){
            Student key=entry.getKey();
            String value=entry.getValue();
            System.out.println(key + "=" +value);
        }*/

        hm.forEach((student,s)-> System.out.println(student + "=" + s));
    }
}
