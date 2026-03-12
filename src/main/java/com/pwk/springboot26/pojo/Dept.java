package com.pwk.springboot26.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dept {

    private int id;
    private String name;
    private Date updateTime;
}
