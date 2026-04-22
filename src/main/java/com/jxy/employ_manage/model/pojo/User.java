package com.jxy.employ_manage.model.pojo;

import lombok.Data;

import java.io.Serializable;

@Data
public class User implements Serializable {
    private Long id;

    private String name;

    private String post;

    private String area;

    private String state;

    private String createTime;

    private String isDelete;

}