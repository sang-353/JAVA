package com.sang.string;

import java.util.Scanner;

public class 金额转换 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Money;
        while(true){
            System.out.println("请输入一个金额");
            Money = sc.nextInt();
            if(Money >= 0 && Money <= 9999999){
                break;
            }else {
                System.out.println("金额无效");
            }

        }
        String MoneyStr = "";
        while(true){
            int number = Money % 10;
            String cn = getCapitalNumber(number);
            //注意顺序
            MoneyStr = cn + MoneyStr;
            Money = Money/10;
            if(Money == 0){
                break;
            }
        }
        int count = 7 - MoneyStr.length();
        for (int i = count; i > 0; i--) {
            MoneyStr = "零" + MoneyStr;
        }
        String s = "佰拾万仟佰拾元";
        String result = "";
        for (int i = 0; i < 7; i++) {
            result = result + MoneyStr.charAt(i) + s.charAt(i);
        }
        System.out.println(result);
    }

    public static String getCapitalNumber(int Number){
        String table = "零壹贰叁肆伍陆柒捌玖";
        return String.valueOf(table.charAt(Number));
    }
}
