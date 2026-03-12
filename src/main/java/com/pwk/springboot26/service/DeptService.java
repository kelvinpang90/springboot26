package com.pwk.springboot26.service;

import com.pwk.springboot26.pojo.Dept;

import java.util.List;

public interface DeptService {

    public List<Dept> findAll();

    public Dept getDeptById(int id);
}
