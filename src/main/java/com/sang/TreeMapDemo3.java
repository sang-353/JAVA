package com.sang;

import java.util.StringJoiner;
import java.util.TreeMap;

public class TreeMapDemo3 {
    public static void main(String[] args) {

        String s = "agavbapfaavafsdfad";

        TreeMap<Character,Integer> tm = new TreeMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if(tm.containsKey(c)){
                int count = tm.get(c);
                tm.put(c,count+1);
            }else {
                tm.put(c,1);
            }

        }
        //拼接字符串

        //StringBuilder
        /*StringBuilder sb = new StringBuilder();
        tm.forEach((k,v)-> sb.append(k+"(").append(v+")").append(" "));
        */

        //StringJoiner
        StringJoiner sj = new StringJoiner("","","");
        tm.forEach((k,v)->sj.add(k+"(").add(v+")").add(" "));

        System.out.println(sj);
    }
}
