package com.sang.MyFile;

import java.io.File;
import java.io.IOException;

public class FileDemo2 {
    public static void main(String[] args) throws IOException {

        /*File常见方法
        1. public boolean creatNewFile() 创建新文件
        2. public boolean mkdir() 创建单级文件夹
        3. public boolean mkdirs() 创建多级文件夹，也可创建单级文件夹
        4. public boolean delete() 删除文件、空文件夹（不走回收站）

         */

        File file = new File("C:\\Users\\35314\\Desktop\\test\\bbb.txt");
        File file1 = new File("C:\\Users\\35314\\Desktop\\test\\aaa\\b.cpp");
        file.createNewFile();
        System.out.println(file1.createNewFile());

        //File f1 = new File("C:\\Users\\35314\\Desktop\\test\\aaa");
        //File f2 = new File("C:\\Users\\35314\\Desktop\\test\\aaa\\b.cpp");
        //System.out.println(f1.mkdir());
        //System.out.println(f2.mkdirs());

        //System.out.println(f2.delete());
    }
}
