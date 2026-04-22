package com.campusai.mapper;
import com.campusai.entity.DishCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;
@Mapper
public interface DishCategoryMapper {
    @Select("SELECT * FROM dish_category")
    List<DishCategory> list();
}