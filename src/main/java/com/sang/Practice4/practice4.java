package com.sang.Practice4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class practice4 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ArrayList<Integer> list = new ArrayList();
        Collections.addAll(list, 10,5,20,50,100,200,500,800,2,80,300,700);
        MyCallable1 mc = new MyCallable1(list);
        FutureTask f1 = new FutureTask(mc);
        FutureTask f2 = new FutureTask(mc);
        Thread t1 = new Thread(f1);
        Thread t2 = new Thread(f2);
        t1.setName("奖池一");
        t2.setName("奖池二");
        t1.start();
        t2.start();
        int prize1 = (int) f1.get();
        int prize2 = (int) f2.get();
        if (prize2 > prize1) {
            System.out.println("奖池二出了最大奖项" + prize2);
        }else {
            System.out.println("奖池一出了最大奖项" + prize1);
        }
    }
}
