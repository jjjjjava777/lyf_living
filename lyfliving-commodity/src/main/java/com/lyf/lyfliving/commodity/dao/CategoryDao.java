package com.lyf.lyfliving.commodity.dao;

import com.lyf.lyfliving.commodity.entity.CategoryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品分类表
 * 
 * @author lyf
 * @email lyf@gmail.com
 * @date 2025-09-12 14:44:51
 */
@Mapper
public interface CategoryDao extends BaseMapper<CategoryEntity> {
	
}
