package com.sang;

import java.util.ArrayList;
import java.util.Collection;

public class Collection基本方法 {
    public static void main(String[] args) {

        //Collection基本方法


        Collection<String> coll = new ArrayList<>();
        Collection<String> co = new ArrayList<>();

        //添加元素
        //add的返回类型为boolean，若是List则一直为true，若Set则重复时为false
        coll.add("a");
        coll.add("b");
        coll.add("c");
        co.addAll(coll);
        System.out.println(co);
        System.out.println(coll);

        //清空
        //coll.clear();

        //删除元素(boolean)
        //若是collection和set则不能用索引删除
        coll.remove("a");
        System.out.println(coll);

        //判断元素是否包含(boolean)
        //底层依赖equals方法判断，若集合存储的是自定义对象想要用contains判断则需要重写equals方法(在自定义类中Alt+insert选择equals自动创建)
        boolean result = coll.contains("b");
        System.out.println(result);

        //判断集合是否为空
        boolean re2 = coll.isEmpty();

        //获取集合长度
        int size = coll.size();

    }
}
