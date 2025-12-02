package com.sang.Practice1;

public class MyThread1 extends Thread {
        static int ticket = 0;
        @Override
        public void run() {
            while (true) {
                synchronized (MyThread1.class) {
                    try {
                        sleep(50);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    if(ticket < 100){
                        ticket++;
                        System.out.println(getName() + "正在卖第" + ticket + "张票，剩余票量：" + (100-ticket));
                    }else  {
                        break;
                    }
                }
            }

        }


        public MyThread1() {
        }
    }
