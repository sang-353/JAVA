package com.sang.Practice;

import java.io.*;
import java.util.Arrays;

public class p4修改数据 {
    public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("C:\\Users\\35314\\Desktop\\test\\aaa.txt");
        StringBuilder sb = new StringBuilder();
        int b;
        while ((b = fr.read()) != -1){
            sb.append((char)b);
        }
        fr.close();
        System.out.println(sb);
        Integer[] arr = Arrays.stream(sb.toString().split("-"))
                .map(Integer::parseInt)
                .sorted()
                .toArray(Integer[]::new);
        //System.out.println(Arrays.toString(arr));
        FileWriter fw = new FileWriter("C:\\Users\\35314\\Desktop\\test\\bbb.txt");
        String s = Arrays.toString(arr).replace(",","-");
        String result = s.substring(1,s.length()-1);
        fw.write(result);
        fw.close();

    }
}
