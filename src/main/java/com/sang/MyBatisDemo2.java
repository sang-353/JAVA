package com.sang;

import com.sang.mapper.UserMapper;
import com.sang.pojo.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class MyBatisDemo2 {
    public static void main(String[] args) throws IOException {
        //MyBatis代理开发

        //1.加载mybatis的核心配置文件，获取SqlSessionFactory
        String resources = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resources);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        //2.获取SqlSession对象,用它执行sql
        SqlSession sqlSession = sqlSessionFactory.openSession();

        //3.执行sql
        //获取UserMapper代理对象
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        //List<User> users = userMapper.selectAll();
        User user = userMapper.selectById(3);
        System.out.println(user);

        //4.释放资源
        sqlSession.close();
    }
}
