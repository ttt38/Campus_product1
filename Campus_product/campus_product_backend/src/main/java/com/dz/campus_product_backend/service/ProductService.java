package com.dz.campus_product_backend.service;

import com.dz.campus_product_backend.entity.Product;
import com.dz.campus_product_backend.vo.ResultVO;

public interface ProductService {
    ResultVO createProduct(Product product);
}
