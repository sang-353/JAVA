package com.sang.Practice3;

import java.util.ArrayList;
import java.util.Collections;

public class MyThread3 extends Thread {
    ArrayList<Integer> list;

    public MyThread3(ArrayList<Integer> list) {
        this.list = list;
    }

    @Override
    public void run() {
        ArrayList<Integer> boxList = new ArrayList<>();
        while (true) {
            synchronized (MyThread3.class) {
                if (list.size() == 0) {
                        System.out.println(getName() + "的最大奖项：" + Collections.max(boxList));
                        System.out.println(getName()+ "总和：" + boxList.stream().mapToInt(Integer::intValue).sum());
                    break;
                }else {
                    Collections.shuffle(list);
                    int prize = list.remove(0);
                    //System.out.println(getName() + "产生了新的奖项" + prize + "$");
                        boxList.add(prize);
                }
                try {
                    sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
