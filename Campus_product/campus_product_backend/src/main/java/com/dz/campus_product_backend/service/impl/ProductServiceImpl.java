package com.dz.campus_product_backend.service.impl;


import com.dz.campus_product_backend.dao.ProductMapper;
import com.dz.campus_product_backend.entity.Product;
import com.dz.campus_product_backend.service.ProductService;
import com.dz.campus_product_backend.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductMapper productMapper;
    @Override
    public ResultVO createProduct(Product product) {
        return ResultVO.success(productMapper.insertProduct(product));
    }
}
