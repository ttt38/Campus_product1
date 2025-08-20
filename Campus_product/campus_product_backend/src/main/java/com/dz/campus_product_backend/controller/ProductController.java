package com.dz.campus_product_backend.controller;

import com.dz.campus_product_backend.entity.Product;
import com.dz.campus_product_backend.entity.User;
import com.dz.campus_product_backend.service.ProductService;
import com.dz.campus_product_backend.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    //发布商品
    @PostMapping("/createproduct")
    public ResultVO createProduct(@RequestBody Product product, HttpSession session){
        product.setCreate_time(String.valueOf(LocalDateTime.now()));
        //获得当前登录者的id
        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null) {
            return ResultVO.error("未登录，无法发布商品");
        }
        product.setUser_id(currentUser.getId());
        return ResultVO.success(productService.createProduct(product));
    }
}
