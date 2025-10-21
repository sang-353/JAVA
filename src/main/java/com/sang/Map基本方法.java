package com.sang;

import java.util.HashMap;
import java.util.Map;

public class Map基本方法 {
    public static void main(String[] args) {

        /*Map共性方法
        1. V put(K key, V value) //添加元素:添加时返回null，覆盖时返回被覆盖的值
        2. V remove(Object key ) //根据键删除键值对元素:返回被删除的值
        3. void clear() //移除所有键值对元素
        4. boolean containsKey(Object key) //判断集合是否包含指定键
        4. boolean containsValue(Object value) //判断集合是否包含指定值
        5. boolean isEmpty() //判断集合是否为空
        6. int size() //集合的长度（键值对个数）
         */


        Map<String,String> map = new HashMap<>();

        map.put("薛桐", "陆诗邈");
        map.put("简清", "鹿饮溪");
        map.put("昭阳", "米彩");

        String value = map.put("昭阳", "简薇");
        //System.out.println(value);

        String value2 = map.remove("昭阳");
        System.out.println(value2);
        //map.clear();
        boolean ck = map.containsKey("昭阳");
        boolean cv = map.containsValue("陆诗邈");
        System.out.println(ck);
        System.out.println(cv);

        boolean empty = map.isEmpty();
        int length = map.size();
        System.out.println(empty);
        System.out.println(length);
        System.out.println(map);
    }
}
