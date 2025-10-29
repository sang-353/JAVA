package com.sang.Practice;

import java.io.*;

public class p2拷贝文件夹 {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\35314\\Desktop\\test\\aaa");
        File file1 = new File("C:\\Users\\35314\\Desktop\\test\\copy");
        copyDir(file,file1);




    }
    public static void copyDir(File src, File dest) throws IOException {
        dest.mkdirs();
        File[] files = src.listFiles();
        for (File file : files) {
            if (file.isFile()){
                FileInputStream fis = new FileInputStream(file);
                //拷贝，传参都应是file类型
                FileOutputStream fos = new FileOutputStream(new File(dest, file.getName()));
                byte[] bs = new byte[1024 * 1024 * 5];
                int len;
                while ((len = fis.read(bs)) != -1){
                    fos.write(bs, 0, len);
                }
                fos.close();
                fis.close();
            }else {
                copyDir(file,new File(dest,file.getName()));
            }
        }

    }
}
