package com.sang;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class List集合方法 {
    public static void main(String[] args) {

        /*List集合特有方法
        1. void add(int index, E element)//指定位置插入指定元素
        2. E remove(int index) //删除指定元素并返回被删元素
        3. E set(int index, E element) //修改指定元素并返回被修改元素
        4. E get(int index) //返回指定索引处元素
         */


        /*ListIterator列表迭代器
        使用方法和迭代器一致，额外添加了一个方法：在遍历的过程中可以添加元素
         */
        List<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);

        list.add(2,2);
        //list.forEach(s->System.out.println(s));

        list.remove(0);
        for (Integer i : list) {
            System.out.println(i);
        }

        list.set(0, 1);
        list.forEach(s->System.out.println(s));


        ListIterator<Integer> it = list.listIterator();
        while (it.hasNext()) {
            int i = it.next();
            if(i == 2)
                it.add(4);
        }
        System.out.println(list);
    }
}
