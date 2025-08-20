package com.dz.campus_product_backend.service;

import com.dz.campus_product_backend.entity.User;
import com.dz.campus_product_backend.vo.ResultVO;
import org.apache.ibatis.annotations.Param;

public interface UserService {
    ResultVO register(User user);
    ResultVO login(String username, String password);
    ResultVO updateUser(User user);
    Object findById(String id);
}
