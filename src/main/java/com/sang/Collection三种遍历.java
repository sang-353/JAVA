package com.sang;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Collection三种遍历 {
    public static void main(String[] args) {
        /*Collection三种遍历方法
        1. 迭代器遍历
        2. 增强for循环
        3. lambda表达式遍历
         */



        /*迭代器遍历三个方法
        1. Iterator<E> iterator; 默认指向0索引处
        2. boolean hasNext; 判断当前指向是否有元素
        3. E next(); 获取当前元素并移动向下一元素 若无元素则报错NoSuchElementException
           遍历过程中不能用集合里的方法删改元素，删除可用迭代器里的remove方法
           遍历完指针不复位
           next()方法一个循环内只能用一次
         */
        Collection<String> coll = new ArrayList<>();
        coll.add("a");
        coll.add("b");
        coll.add("c");
        coll.add("d");

        Iterator<String> it = coll.iterator();
        while (it.hasNext()) {
            String s = it.next();
            System.out.println(s);
        }

        /*增强for循环遍历
        1. 所有单列集合和数组才能用
        2. 底层是迭代器
        3. 不能改动数据
            集合名字+for回车快速生成
         */
        for (String s : coll) {
            System.out.println(s);
        }

        /* Lambda表达式方法
        default void forEach(Consumer<? super T> action):
         */

        /*利用匿名内部类的形式
        底层原理是自己遍历集合依次得到每个元素，并传递给下面的accept方法，s依次表示每一个数据
        coll.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });*/

        //Lambda表达式
        //()->{}
        coll.forEach((s -> {
            System.out.println(s);
        }));
        //简写
        coll.forEach(s -> System.out.println(s));
    }
}
