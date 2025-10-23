package com.sang.MyFile;

import java.io.File;

public class FileDemo3 {
    public static void main(String[] args) {
        /*File遍历
        public File[] listFiles() 获取当前该路径下所有内容
        路径不存在或路径是文件返回Null
        路径是空文件夹返回长度为0数组，非空文件夹则返回里面所有文件和文件夹的路径在File数组中（包含隐藏文件）
         */

        File f1 = new File("C:\\Users\\35314\\Desktop\\test\\aaa");
        File[] arr = f1.listFiles();
        for (File file : arr) {
            if (file.isFile() && file.getName().endsWith(".cpp")) {
                System.out.println(file);
            }
        }
    }
}
