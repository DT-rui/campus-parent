package com.campusai.service;

import com.campusai.entity.DishStat;
import java.util.List;

public interface DishStatService {
    // 获取热门菜品（直接取最新/最多的，不依赖销量）
    List<DishStat> getHotDish();

    // 获取热门套餐
    List<DishStat> getHotPackage();
}