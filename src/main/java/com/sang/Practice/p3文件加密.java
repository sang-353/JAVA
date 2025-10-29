package com.sang.Practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class p3文件加密 {
    public static void main(String[] args) throws IOException {
        //FileInputStream fis = new FileInputStream("E:\\35314\\Documents\\XiLian.jpg");
        FileInputStream fis2 = new FileInputStream("E:\\35314\\Documents\\ency.jpg");

        //FileOutputStream fos1 = new FileOutputStream("E:\\35314\\Documents\\ency.jpg");
        //解密
        FileOutputStream fos2 = new FileOutputStream("E:\\35314\\Documents\\redu.jpg");

        //加密
        int b;
        while ((b = fis2.read()) != -1){
            fos2.write(b ^ 91);
            //fos2.write(b ^ 91);
        }
        fos2.close();
        //fos2.close();
        fis2.close();
    }
}
