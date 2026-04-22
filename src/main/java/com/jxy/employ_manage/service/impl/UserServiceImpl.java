package com.jxy.employ_manage.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.jxy.employ_manage.execption.BadRequestException;
import com.jxy.employ_manage.mapper.UserMapper;
import com.jxy.employ_manage.model.pojo.User;
import com.jxy.employ_manage.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public void add(User user) {
        int insert = userMapper.insert(user);
        if (insert != 1) {
            throw new BadRequestException("新增用户失败，请重试！");
        }
    }

    @Override
    public void update(User user) {
        int i = userMapper.updateById(user);
        if (i != 1) {
            throw new BadRequestException("更新用户失败，请重试！");
        }
    }

    @Override
    public void changeState(User user) {
        int i = userMapper.updateById(user);
        if (i != 1) {
            throw new BadRequestException("停用/删除用户失败，请重试！");
        }
    }

    @Override
    public void export(User user) {

    }

    @Override
    public List<User> queryList(User user) {
        PageHelper.startPage(1, 10);
        LambdaQueryWrapper<User> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        List<User> userList = userMapper.queryList(user);
        return userList;
    }
}
