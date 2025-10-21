package com.sang;

public class Math接口 {
    public static void main(String[] args) {
        float a = 8.2f;
        double b = Math.random();//随机数范围[0.0, 1.0)
        System.out.println(Math.floor(Math.random() * 100 + 1));//范围[1.0,100.0]
        /*System.out.println(a);
        System.out.println(Math.round(a));//四舍五入
        System.out.println(Math.abs(a));
        System.out.println(Math.floor(a));//向下取整
        System.out.println(Math.ceil(a));//向上取整
        System.out.println(Math.PI);
        System.out.println(Math.E);*/
        System.out.println(Math.sqrt(a));//开平方
        System.out.println(Math.cbrt(a));//开立方
        //System.out.println(Math.abs(-2147483648));
        //System.out.println(Math.absExact(-2147483648));//超出范围则报错
    }
}
