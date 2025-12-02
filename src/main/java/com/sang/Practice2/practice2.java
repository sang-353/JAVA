package com.sang.Practice2;

public class practice2 {
    public static void main(String[] args) {

        MyThread2 t1 = new MyThread2("A");
        MyThread2 t2 = new MyThread2("B");
        MyThread2 t3 = new MyThread2("C");
        MyThread2 t4 = new MyThread2("D");
        MyThread2 t5 = new MyThread2("E");
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}
