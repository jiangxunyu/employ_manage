package com.jxy.employ_manage.controller;

import com.jxy.employ_manage.model.pojo.User;
import com.jxy.employ_manage.service.UserService;
import com.jxy.employ_manage.utils.ResultUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Api("用户管理")
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @ApiOperation("添加用户")
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public Map<String,Object> add(@RequestBody User user){
        Map<String,Object> result = new HashMap<>();
        userService.add(user);
        result.put("data","新增用户成功！");
        return ResultUtil.resultSuccess(result);
    }

    @ApiOperation("更新用户")
    @RequestMapping(value = "/update",method = RequestMethod.POST)
    public Map<String,Object> update(@RequestBody User user){
        Map<String,Object> result = new HashMap<>();
        userService.update(user);
        result.put("data","更新用户成功！");
        return ResultUtil.resultSuccess(result);
    }

    @ApiOperation("停用/删除用户")
    @RequestMapping(value = "/changeState",method = RequestMethod.POST)
    public Map<String,Object> changeState(@RequestBody User user){
        Map<String,Object> result = new HashMap<>();
        userService.changeState(user);
        result.put("data","停用/删除用户成功！");
        return ResultUtil.resultSuccess(result);
    }

    @ApiOperation("查询用户列表")
    @RequestMapping(value = "/queryList",method = RequestMethod.POST)
    public Map<String,Object> list(@RequestBody User user){
        Map<String,Object> result = new HashMap<>();
        List<User> userList = userService.queryList(user);
        result.put("data",userList);
        return ResultUtil.resultSuccess(result);
    }

    @ApiOperation("导出excel")
    @RequestMapping(value = "/export",method = RequestMethod.POST)
    public Map<String,Object> export(@RequestBody User user){
        Map<String,Object> result = new HashMap<>();
        userService.export(user);
        result.put("data","导出excel成功！");
        return ResultUtil.resultSuccess(result);
    }
}
