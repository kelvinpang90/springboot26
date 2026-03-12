package com.pwk.springboot26.controller;

import com.pwk.springboot26.pojo.Dept;
import com.pwk.springboot26.pojo.Result;
import com.pwk.springboot26.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping(value = "/depts")
    @ResponseBody
    public Result findAll() {
        List<Dept> depts = deptService.findAll();
        return Result.success(depts);
    }

    @GetMapping(value = "/depts/{id}")
    @ResponseBody
    public Result findById(@PathVariable int id) {
        return Result.success(deptService.getDeptById(id));
    }
}
