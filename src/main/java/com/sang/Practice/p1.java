package com.sang.Practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class p1 {
    public static void main(String[] args) throws IOException {
        FileOutputStream fos = new FileOutputStream("C:\\Users\\35314\\Desktop\\test\\bbb.txt");
        FileInputStream fis = new FileInputStream("C:\\Users\\35314\\Desktop\\test\\aaa.txt");
        byte[] bs = new byte[5 * 1024];
        //int len = fis.read(bs);
        //String str = new String(bs,0,len);
        //System.out.println(str);
        int len;
        while ((len = fis.read(bs)) != -1) {
            fos.write(bs, 0, len);
        }
        fis.close();
        fos.close();

    }
}
