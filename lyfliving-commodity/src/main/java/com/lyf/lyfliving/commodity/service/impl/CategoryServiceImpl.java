package com.lyf.lyfliving.commodity.service.impl;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lyf.common.utils.PageUtils;
import com.lyf.common.utils.Query;

import com.lyf.lyfliving.commodity.dao.CategoryDao;
import com.lyf.lyfliving.commodity.entity.CategoryEntity;
import com.lyf.lyfliving.commodity.service.CategoryService;


@Service("categoryService")
public class CategoryServiceImpl extends ServiceImpl<CategoryDao, CategoryEntity> implements CategoryService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<CategoryEntity> page = this.page(
                new Query<CategoryEntity>().getPage(params),
                new QueryWrapper<CategoryEntity>()
        );

        return new PageUtils(page);
    }

    @Override
    public List<CategoryEntity> listTree() {
        List<CategoryEntity> entities = baseMapper.selectList(null);
        List<CategoryEntity> categoryTree = entities.stream().filter(category -> category.getParentId() == 0)
                .map((category) -> {
                    category.setChildrenCategory(getChildCategory(entities, category));
                    return category;
                })
                .sorted((category1, category2) -> {
                    return (category1.getSort() == null ? 0 : category1.getSort()) -
                            (category2.getSort() == null ? 0 : category2.getSort());
                })
                .collect(Collectors.toList());
        return categoryTree;
    }

    @Override
    public Long[] getCascadedCategoryId(Long categoryId) {
        List<Long> arrayList = new ArrayList<>();
        getParentId(categoryId, arrayList);
        Collections.reverse(arrayList);
        return arrayList.toArray(new Long[arrayList.size()]);
    }

    //层级调用parentId直至等于0
    private List<Long> getParentId(Long categoryId, List<Long> arrayList) {
        CategoryEntity categoryEntity = baseMapper.selectById(categoryId);
        arrayList.add(categoryId);
        if (categoryEntity.getParentId() != 0) {
            getParentId(categoryEntity.getParentId(), arrayList);
        }
        return arrayList;
    }

    public List<CategoryEntity> getChildCategory(List<CategoryEntity> all, CategoryEntity root) {
        return all.stream().filter(categoryEntity -> categoryEntity.getParentId().equals(root.getId()))
                .map(category -> {
                    category.setChildrenCategory(getChildCategory(all, category));
                    return category;
                })
                .sorted((category1, category2) -> {
                    return (category1.getSort() == null ? 0 : category1.getSort()) -
                            (category2.getSort() == null ? 0 : category2.getSort());
                })
                .collect(Collectors.toList());
    }

}