package com.lyf.lyfliving.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lyf.common.utils.PageUtils;
import com.lyf.lyfliving.commodity.entity.CategoryEntity;

import java.util.List;
import java.util.Map;

/**
 * 商品分类表
 *
 * @author lyf
 * @email lyf@gmail.com
 * @date 2025-09-12 14:44:51
 */
public interface CategoryService extends IService<CategoryEntity> {

    PageUtils queryPage(Map<String, Object> params);

    //返回所有分类及其子分类
    List<CategoryEntity> listTree();

    Long[] getCascadedCategoryId(Long categoryId);
}

