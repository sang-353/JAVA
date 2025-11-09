package com.sang.mapper;

import com.sang.pojo.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface UserMapper {

    List<User> selectAll();
    User selectById(Integer id);
    //List<User> selectByCondition(@Param("userName") String userName,
    //                           @Param("gender") String gender,@Param("age") Integer age);
    //List<User> selectByCondition(User user);
    //List<User> selectByCondition(Map map);
    List<User> selectByCondition(@Param("keyword") String keyword, @Param("value") String value);

    void add(User user);
    int addOrder(User user);
    void update(User user);
    int remove (@Param("ids") List<Long> userIds);

}
