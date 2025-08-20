package com.dz.campus_product_backend.dao;

import com.dz.campus_product_backend.entity.Product;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper {
    int insertProduct(Product product);
}
