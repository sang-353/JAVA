package com.sang.MyException;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ChrysosHeir ch = new ChrysosHeir();
        while (true) {
            try {
                System.out.println("请输入姓名");
                ch.setName(sc.nextLine());
                System.out.println("请输入年龄");
                ch.setAge(sc.nextInt());
                sc.nextLine();
                System.out.println("请输入命途");
                ch.setPaths(sc.nextLine());
                break;
            } catch (NameFormatException e) {
                System.out.println("姓名长度只能在2-10之间");
            }catch (AgeFormatException e){
                System.out.println("年龄需在18-1500之间");
                sc.nextLine();
            }
        }

        System.out.println(ch);
    }
}
