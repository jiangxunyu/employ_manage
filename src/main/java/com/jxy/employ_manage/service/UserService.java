package com.jxy.employ_manage.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jxy.employ_manage.model.pojo.User;

import java.util.List;

/**
 * @author jxy
 * @date 2021/8/23
 * @Description
 */
public interface UserService extends IService<User> {

    void add(User user);

    void update(User user);

    void changeState(User user);

    void export(User user);

    List<User> queryList(User user);
}
