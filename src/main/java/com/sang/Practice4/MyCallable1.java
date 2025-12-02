package com.sang.Practice4;

import com.sang.Practice3.MyThread3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;

import static java.lang.Thread.sleep;

public class MyCallable1 implements Callable<Integer> {
    ArrayList<Integer> list;

    public MyCallable1(ArrayList<Integer> list) {
        this.list = list;
    }

    @Override
    public Integer call() throws Exception {
        ArrayList<Integer> boxList = new ArrayList<>();
        int maxPrize;
        while (true) {
            synchronized (MyThread3.class) {
                if (list.size() == 0) {
                    maxPrize = Collections.max(boxList);
                    System.out.println(boxList);

                    break;
                }else {
                    Collections.shuffle(list);
                    int prize = list.remove(0);
                    //System.out.println(getName() + "产生了新的奖项" + prize + "$");
                    boxList.add(prize);
                }
                try {
                    sleep(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return maxPrize;
    }
}
