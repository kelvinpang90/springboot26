package com.pwk.springboot26.mapper;

import com.pwk.springboot26.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {

//    @Select("select * from user")
    public List<User> findAll();

}
