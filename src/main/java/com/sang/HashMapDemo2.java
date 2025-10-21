package com.sang;

import java.util.*;

public class HashMapDemo2 {
    public static void main(String[] args) {

        /*80个人投票，得到票数最多的选项
         */

        String[] arr= {"北京", "上海", "广州", "深圳"};



        ArrayList<String> list = new ArrayList();

        Random r = new Random();
        for (int i = 0; i <= 80; i++) {

            int index = r.nextInt(arr.length);
            list.add(arr[index]);
        }

        HashMap<String, Integer> hm = new HashMap<>();

        for(String name : list){
            if(hm.containsKey(name)){
                int count = hm.get(name);
                hm.put(name, count + 1);
            }else{
                hm.put(name,1);
            }
        }

        System.out.println(hm);
        int max = 0;
        Set<Map.Entry<String, Integer>> entries = hm.entrySet();
        for(Map.Entry<String, Integer> entry : entries){
            if(entry.getValue() > max){
                max = entry.getValue();
            }
        }
        for(Map.Entry<String, Integer> entry : entries){
            if(entry.getValue() == max){
                System.out.println(entry.getKey());
            }
        }

    }
}
