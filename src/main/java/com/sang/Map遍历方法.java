package com.sang;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Map遍历方法 {
    public static void main(String[] args) {

        /*Map遍历方法
        1. 键找值
        2. 键值对
        3. lambda表达式 //底层就是第二种方法
         */

        Map<String,String> map = new HashMap<>();

        map.put("薛桐", "陆诗邈");
        map.put("简清", "鹿饮溪");
        map.put("昭阳", "米彩");


        //键找值遍历

        Set<String> keys = map.keySet(); //获取map里的键到集合keys里

        /*for (String key : keys) {
            String value = map.get(key);
            System.out.println(key+"="+value);
        }*/

        /*Iterator<String> it = keys.iterator();
        while(it.hasNext()){
            String key = it.next();
            String value = map.get(key);
            System.out.println(key+"="+value);
        }*/

        /*keys.forEach(key -> {
            String value = map.get(key);
            System.out.println(key+"="+value);
        });*/


        //键值对遍历

        Set<Map.Entry<String,String>> entries= map.entrySet();

        for(Map.Entry<String,String> entry:entries){
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key+"="+value);
        }

        /*Iterator<Map.Entry<String,String>> iterator = entries.iterator();
        while(iterator.hasNext()){
            Map.Entry<String,String> entry = iterator.next();
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key+"="+value);
        }*/

        /*entries.forEach(entry->{
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key+"="+value);
        });*/


        //lambda表达式遍历
        map.forEach((k,v)-> System.out.println(k+"="+v));

    }
}
