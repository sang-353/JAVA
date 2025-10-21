package com.sang.genericity;

import java.util.ArrayList;

public class generDemo4 {
    public static void main(String[] args) {

        //定义一个方法，形参是一个集合但是集合中的数据类型不确定

        ArrayList<Ye> list1 = new ArrayList<>();
        ArrayList<Fu> list2=new ArrayList<>();
        ArrayList<Zi> list3=new ArrayList<>();

        method1(list1);
        method1(list2);
        method1(list3);

        method2(list2);


    }

    public static void method1(ArrayList<? extends Ye> list){

    }
    public static void method2(ArrayList<? super Fu> list){

    }
}

class Ye{

}

class Fu extends Ye{

}

class Zi extends Fu{

}