package com.dz.campus_product_backend.service.impl;

import com.dz.campus_product_backend.dao.UserMapper;
import com.dz.campus_product_backend.entity.User;
import com.dz.campus_product_backend.service.UserService;
import com.dz.campus_product_backend.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    //注册功能
    @Override
    public ResultVO register(User user) {
        if(userMapper.findByUsername(user.getUsername()) != null){
            return ResultVO.error("用户名已存在");
        }
        user.setRole("2");
        user.setCreate_time(String.valueOf(LocalDateTime.now()));
        userMapper.insertUser(user);
        return ResultVO.success("注册成功");
    }
    //登录功能
    @Override
    public ResultVO login(String username,String password) {
        User user = userMapper.login(username,password);
        return user!=null?ResultVO.success(user):ResultVO.error("用户名或密码错误");
    }
    @Override
    public ResultVO updateUser(User user){
        if(user.getUsername().equals("admin"))
        {
            return ResultVO.error("此用户名不可使用");
        }
        User old=userMapper.findById(user.getId());
        if(old == null)
            return ResultVO.error("用户不存在");
        if(user.getPassword()==null||user.getPassword().isEmpty()){
            //如果更新密码为空，保持不变
            user.setPassword(old.getPassword());
        }
        user.setCreate_time(String.valueOf(String.valueOf(LocalDateTime.now())));
        userMapper.updateUser(user);
        return ResultVO.success("更新成功");

    }

    @Override
    public Object findById(String id) {
        return userMapper.findById(id);
    }

}
