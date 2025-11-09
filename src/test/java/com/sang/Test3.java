package com.sang;

import com.sang.mapper.UserMapper;
import com.sang.pojo.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class Test3 {
    private SqlSession sqlSession;
    private UserMapper userMapper;
    @Before
    public void init() throws IOException {
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        sqlSession = sqlSessionFactory.openSession(true);
        userMapper = sqlSession.getMapper(UserMapper.class);

    }
    @Test
    public void testSelectById() throws IOException {
        User user = userMapper.selectById(2);
        System.out.println(user);
    }

    @Test
    public void testSelectByCondition() throws IOException {
        //List<User> users = userMapper.selectByCondition("age","19");
        List<User> users = userMapper.selectByCondition("username","sang");
        System.out.println(users);
    }

    @Test
    public void testInsert() throws IOException {
        User user = new User();
        user.setAge(100);
        user.setUsername("iphone");
        user.setPassword("133389");
        user.setGender("f");
        int order = userMapper.addOrder(user);
        int id = user.getId();
        System.out.println(order);
        System.out.println(id);
    }

    @Test
    public void testUpdate() throws IOException {
        User user = new User();
        user.setId(9);
        user.setAge(100);
        user.setUsername("iphone");
        user.setPassword("19920701");
        userMapper.update(user);
    }

    @Test
    public void testRemove() throws IOException {
        List<Long> ids = new ArrayList<>();
        ids.add(3L);
        ids.add(5L);
        int removed = userMapper.remove(ids);
        System.out.println(removed);
    }

}
