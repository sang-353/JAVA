package com.sang.genericity;

import java.util.Arrays;

//在编写一个类的时候，如果不确定类型，就可以定义为泛型
public class MyArrayList<E>{
    Object[] obj = new Object[10];
    int size;

    public boolean add(E e){
        obj[size] = e;
        size++;
        return true;
    }

    public E get(int index){
        return (E)obj[index];
    }

    @Override
    public String toString() {
        return Arrays.toString(obj);
    }
}
