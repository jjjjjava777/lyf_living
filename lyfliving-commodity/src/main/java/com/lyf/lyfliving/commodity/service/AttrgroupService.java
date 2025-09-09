package com.lyf.lyfliving.commodity.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lyf.common.utils.PageUtils;
import com.lyf.lyfliving.commodity.entity.AttrgroupEntity;

import java.util.Map;

/**
 * 家居商品属性分组
 *
 * @author lyf
 * @email lyf@gmail.com
 * @date 2025-09-18 16:41:34
 */
public interface AttrgroupService extends IService<AttrgroupEntity> {
    PageUtils queryPage(Map<String, Object> params);
    PageUtils queryPage(Map<String, Object> params, Long categoryId);
}