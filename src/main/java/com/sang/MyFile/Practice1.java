package com.sang.MyFile;

import java.io.File;

public class Practice1 {
    public static void main(String[] args) {

        /*practices
        找到电脑里所有以avi结尾的电影
        ！！！递归 ！！！
        步骤：
        1. 进入
        2. 遍历
        3. 判断
        4. 判断
         */

    findAVI();

    }

    public static void findAVI(){
        File[] arr = File.listRoots();
        for (File file : arr) {
            findAVI(file);
        }
    }

    public static void findAVI(File src){
        //进入
        File[] files = src.listFiles();
        if (files != null) {
            //遍历
            for (File file : files) {
                //判断*2
                if (file.isFile() && file.getName().endsWith(".circ")) {
                    System.out.println(file);
                } else{
                    findAVI(file);
                }
            }
        }

    }
}
