package com.campusai.mapper;

import com.campusai.entity.Package;
import com.campusai.entity.PackageDish;
import org.apache.ibatis.annotations.*;
import java.util.List;

public interface PackageMapper {

    @Insert("INSERT INTO package(merchant_id,name,price,status) VALUES(#{merchantId},#{name},#{price},#{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Package pkg);

    @Insert("<script>INSERT INTO package_dish(package_id,dish_id) VALUES <foreach collection='list' item='item' separator=','>(#{item.packageId},#{item.dishId})</foreach></script>")
    int insertPackageDishBatch(@Param("list") List<PackageDish> list);

    // 修复：正确查询套餐 + 关联菜品
    @Select("SELECT * FROM package WHERE id=#{id}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "merchant_id", property = "merchantId"),
            @Result(column = "name", property = "name"),
            @Result(column = "price", property = "price"),
            @Result(column = "status", property = "status"),
            @Result(column = "id", property = "dishList",
                    many = @Many(select = "com.campusai.mapper.DishMapper.selectByPackageId"))
    })
    Package selectById(Long id);

    // 修复：列表也自动加载菜品（关键！！！）
    @Select("SELECT * FROM package ORDER BY id DESC")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "merchant_id", property = "merchantId"),
            @Result(column = "name", property = "name"),
            @Result(column = "price", property = "price"),
            @Result(column = "status", property = "status"),
            @Result(column = "id", property = "dishList",
                    many = @Many(select = "com.campusai.mapper.DishMapper.selectByPackageId"))
    })
    List<Package> selectPage();

    @Update("UPDATE package SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    @Update("UPDATE package SET name=#{name}, price=#{price} WHERE id=#{id}")
    int update(Package pkg);

    @Delete("DELETE FROM package WHERE id=#{id}")
    int deleteById(Long id);

    @Delete("DELETE FROM package_dish WHERE package_id=#{packageId}")
    int deletePackageDishByPackageId(Long packageId);
}