package com.dz.campus_product_backend.service.impl;

import com.dz.campus_product_backend.dao.CategoryMapper;
import com.dz.campus_product_backend.service.CategoryService;
import com.dz.campus_product_backend.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public ResultVO listCategories() {
        return ResultVO.success(categoryMapper.getCategories());
    }
}
