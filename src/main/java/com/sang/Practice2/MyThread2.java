package com.sang.Practice2;

import java.math.BigDecimal;
import java.util.Random;

public class MyThread2 extends  Thread {
    static BigDecimal money = new BigDecimal("100"); //用BigDecimal避免精度问题
    static int person = 3; //抢红包人数
    static final BigDecimal MIN = new BigDecimal("0.01"); //设置最小金额
    static final Random r = new Random(); //静态随机对象，避免重复创建
    @Override
    public void run() {
        synchronized (MyThread2.class) {
            if(person == 0){
                System.out.println(getName() + "没有抢到!");
            }else {
                BigDecimal prize;
                if (person == 1){
                    prize = money;
                }else {
                    BigDecimal bounds = money.subtract(MIN.multiply(new BigDecimal(person-1)));
                    //使得随机数在[MIN,bounds)之间
                    double val = MIN.doubleValue() + r.nextDouble(bounds.subtract(MIN).doubleValue());
                    prize = new BigDecimal(val).setScale(2, BigDecimal.ROUND_HALF_UP);
                }
                money = money.subtract(prize);
                person--;
                System.out.println(getName() + "抢到了" + prize + "$");
            }

        }
    }

    public MyThread2() {
    }

    public MyThread2(String name) {
        super(name);
    }
}
