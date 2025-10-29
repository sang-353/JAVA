package com.sang.MyIO;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class 压缩流 {
    public static void main(String[] args) throws IOException {
        /*
        压缩一个文件夹
         */

        File src = new File("C:\\Users\\35314\\Desktop\\test\\aaa");
        File destParent = src.getParentFile();
        File dest = new File(destParent,src.getName()+".zip");
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(dest));
        toZip(src,zos,src.getName());
        zos.close();


    }
    /*
    作用：获取src里面的每一个文件，变成ZipEntry对象，放入到压缩包中
    参数一：数据源
    参数二：压缩流
    参数三：压缩包内部的路径
     */

    public static void toZip(File src, ZipOutputStream zos, String name) throws IOException {
        File[] files = src.listFiles();
        for (File file : files) {
            if (file.isFile()){
                //是文件，则变成ZipEntry对象，放入到压缩包中
                ZipEntry entry = new ZipEntry(name + "\\" +file.getName());
                zos.putNextEntry(entry);//告诉Zip流接下来写入的是name + "\\" +file.getName()的内容
                //读取文件中的数据，写到压缩包中
                FileInputStream fis = new FileInputStream(file);
                int len;
                byte[] buffer = new byte[1024];
                while ((len = fis.read(buffer)) != -1) {
                    zos.write(buffer, 0, len);
                }
                fis.close();
                zos.closeEntry();//标记该文件类容结束
            }else {
                //是文件夹则递归
                toZip(file,zos,name + "\\" +file.getName());
            }
        }
    }
}
