package com.sang.MyIO;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class 解压缩流 {
    public static void main(String[] args) throws IOException {
        /*
        解压缩一个文件夹
         */
        File src = new File("C:\\Users\\35314\\Desktop\\test\\aaa.zip");
        File dest = new File("C:\\Users\\35314\\Desktop\\test\\");
        unZip(src,dest);

    }
    /*
    解压的本质是吧压缩包里面的每一个文件和文件夹读取出来，按照层级拷贝到目的地当中
     */
    public static void unZip(File src, File dest) throws  IOException {
        //创建一个解压缩流来读取压缩包中的数据
        ZipInputStream zis = new ZipInputStream(new FileInputStream(src));

        //表示当前在压缩包中获取到的文件或文件夹
        ZipEntry entry;
        while ((entry = zis.getNextEntry()) != null) {
            File file = new File(dest,entry.toString());
            if (entry.isDirectory()) {
                file.mkdirs();
            }else {
                File parent = file.getParentFile();//创建父目录
                if (!parent.exists()) {
                    parent.mkdirs();
                }
                FileOutputStream fos = new FileOutputStream(new File(dest,entry.toString()));
                byte[] buffer = new byte[1024];
                int len;
                while ((len = zis.read(buffer)) != -1) {
                    fos.write(buffer, 0, len);
                }
                fos.close();
                zis.closeEntry();
            }

        }
        zis.close();
    }
}
