package com.sang;

import com.sang.mapper.UserMapper;
import com.sang.pojo.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

public class Test2 {
    public static void main(String[] args) throws IOException {
        String username = "sang";
        String gender = "m";
        Integer age = 19;
        /*User user = new User();
        user.setUsername(username);
        user.setGender(gender);
        user.setAge(age);*/

        /*HashMap<String,String > map = new HashMap<>();
        map.put("username",username);
        map.put("gender",gender);
        map.put("age","19");*/

        String resources = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resources);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        //2.获取SqlSession对象,用它执行sql
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        //List<User> users = userMapper.selectByCondition("age","19");
        List<User> users = userMapper.selectByCondition("username","sang");
        System.out.println(users);
    }
}
