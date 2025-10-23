package com.sang.MyFile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Practice2 {
    public static void main(String[] args) {

        /*Practice2
        计算一个文件夹大小
        统计一个文件夹中每种文件个数并打印

         */

          File file = new File("C:\\Users\\35314\\Desktop\\test");
          long len = getLen(file);
          System.out.println(len);

          HashMap<String,Integer> count = getCount(file);
          System.out.println(count);


    }

    public static long getLen(File src) {
        long len=0;

        File[] files =  src.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile()){
                    len += file.length();
                }else {
                    len += getLen(file);
                }
            }
        }
        return len;
    }

    public static HashMap<String,Integer> getCount(File src) {
        //定义集合进行统计
        HashMap<String,Integer> hm = new HashMap();
        //进入文件夹
        File[] files =  src.listFiles();
        //遍历
        if (files != null) {
            for (File file : files) {
                //判断
                if (file.isFile()){
                    //文件
                    String name = file.getName();
                    String[] arr = name.split("\\.");
                    //排除无后缀文件
                    if (arr.length >= 2){
                        //处理含多个.的文件
                        String endName = arr[arr.length-1];
                        //键已经存在
                        if (hm.containsKey(endName)){
                            int count = hm.get(endName);
                            hm.put(endName,count+1);
                        }else  {
                            //不存在
                            hm.put(endName,1);
                        }
                    }
                }else {
                    //递归
                    HashMap<String, Integer> sonMap = getCount(file);
                    Set<Map.Entry<String, Integer>> entries = sonMap.entrySet();
                    for (Map.Entry<String, Integer> entry : entries) {
                        String key = entry.getKey();
                        Integer value = entry.getValue();
                        if(hm.containsKey(key)){
                            hm.put(key,hm.get(key)+value);
                        }else {
                            hm.put(key,value);
                        }
                    }

                }
            }
        }
        return hm;
    }
}
