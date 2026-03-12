package com.pwk.springboot26.service.impl;

import com.pwk.springboot26.mapper.DeptMapper;
import com.pwk.springboot26.pojo.Dept;
import com.pwk.springboot26.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public Dept getDeptById(int id) {
        return deptMapper.getDeptById(id);
    }
}
