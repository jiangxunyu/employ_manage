package com.jxy.employ_manage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jxy.employ_manage.model.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    List<User> queryList(User user);
}
