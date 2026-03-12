package com.pwk.springboot26.mapper;

import com.pwk.springboot26.pojo.Dept;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeptMapper {

    @Select("select id,name,update_time from dept order by update_time desc;")
    List<Dept> findAll();

    Dept getDeptById(int id);

    @Delete("delete from dept where id=#{id}")
    void deleteById(int id);


    Dept save(Dept dept);

    Dept update(Dept dept);
}
