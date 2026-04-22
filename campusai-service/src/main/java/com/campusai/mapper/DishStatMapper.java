package com.campusai.mapper;

import com.campusai.entity.DishStat;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface DishStatMapper {

    // 直接从 dish 表查，按 id 排序，取前 10 条 → 真实数据！
    @Select("SELECT id AS dishId, name AS dishName, price, image " +
            "FROM dish " +
            "ORDER BY id DESC LIMIT 10")
    List<DishStat> findHotDish();

    // 套餐也一样
    @Select("SELECT id AS packageId, name AS packageName, price, image " +
            "FROM package " +
            "ORDER BY id DESC LIMIT 10")
    List<DishStat> findHotPackage();
}