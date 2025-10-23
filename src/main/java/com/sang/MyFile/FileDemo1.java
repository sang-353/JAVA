package com.sang.MyFile;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileDemo1 {
    public static void main(String[] args) {

        /*方法
        1. public File(String pathname) 根据文件路径创建文件对象
        2. public File(String parent , String child) 根据父路径名字符串和子路径名字符串创建文件对象
        3. public File(File parent , String child) 根据父路径对应文件对象和子路径名字符串创建文件对象
        4. public boolean isDirectory()
        5. public boolean isFile()
        6. public boolean exists()
        7. public long length() 返回文件大小（字节），无法获取文件夹大小
        8. public String getAbsolutePath() 绝对路径
        9. public String getPath() 相对路径
        10. public String getName()
        11. public long lastModified() 文件最后修改时间（毫秒）

         */

        String str = "C:\\Users\\35314\\Desktop\\test\\aaa.txt";
        File file = new File(str);
        //System.out.println(file);

        File file1 = new File("C:\\Users\\35314\\Desktop");
        File file2 = new File(file1,"\\test\\aaa.txt");
        //System.out.println(file2);

        System.out.println(file2.length());
        System.out.println(file2.getName());
        long time = file2.lastModified();
        System.out.println(time);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //System.out.println(sdf.format(new Date())); 输出当前时间
        //最后更改时间
        System.out.println(sdf.format(time));

    }
}
