package com.dz.campus_product_backend.controller;

import com.dz.campus_product_backend.entity.User;
import com.dz.campus_product_backend.service.UserService;
import com.dz.campus_product_backend.vo.ResultVO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResultVO register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public ResultVO login(@RequestBody Map<String, String> map, HttpServletRequest request) {
        User user = (User) userService.login(map.get("username"), map.get("password")).getData();
        if (user != null) {
            request.getSession().setAttribute("user", user);
            return ResultVO.success(user);
        } else {
            return ResultVO.error("用户名或密码错误");
        }
    }
    @PostMapping("/update")
    public ResultVO update(@RequestBody User user){
        return userService.updateUser(user);
    }
    @GetMapping("/information")
    public ResultVO getInfo(HttpServletRequest request){
        User loginUser=(User) request.getSession().getAttribute("user");
        if(loginUser!=null){
            return ResultVO.success(userService.findById(loginUser.getId()));
        }
        return ResultVO.error("未登录");
    }


}
