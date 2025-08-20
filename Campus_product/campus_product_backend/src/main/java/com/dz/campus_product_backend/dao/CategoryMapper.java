package com.dz.campus_product_backend.dao;

import com.dz.campus_product_backend.entity.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {
    List<Category> getCategories();
}
