package com.sang.Practice3;

import java.util.ArrayList;
import java.util.Collections;

public class practice3 {
    public static void main(String[] args) {
        /*
        一个抽奖池存放奖励金额{10，5，20，50，100，200，500，800，2，80，300，700}
        创建两个抽奖箱，随机从奖池里获取奖项并打印
         */
        /*
        分别打印两个抽奖箱抽出的最大奖和奖项金额总和
         */
        //共享的两种方法：1.构造方法传递 2. 静态共享

        ArrayList<Integer> list = new ArrayList();
        Collections.addAll(list, 10,5,20,50,100,200,500,800,2,80,300,700);
        MyThread3 t1 = new MyThread3(list);
        MyThread3 t2 = new MyThread3(list);
        MyThread3 t3 = new MyThread3(list);
        t1.setName("奖池一");
        t2.setName("奖池二");
        t3.setName("奖池三");
        t1.start();
        t2.start();
        t3.start();


    }
}
