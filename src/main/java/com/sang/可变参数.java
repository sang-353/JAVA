package com.sang;

public class 可变参数 {
    public static void main(String[] args) {

        /*注意
        1.在方法的形参中最多写一个可变参数
        2.可变参数写在形参的最后
        3.可变参数的本质是一个数组
         */

        //int [] arr = {1,2,3,4,5,6,7,8,9,10};
        int sum = getSum(1,2,3,4,5,6,7,8,9,10);

        System.out.println(sum);

    }
    public static int getSum(int ... arg){
        int sum = 0;
        for(int a:arg){
            sum+=a;
        }
        return sum;
    }


}
