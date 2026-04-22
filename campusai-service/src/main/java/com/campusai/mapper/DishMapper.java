package com.campusai.mapper;

import com.campusai.entity.Dish;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface DishMapper {

    // 查询所有菜品
    @Select("SELECT * FROM dish")
    List<Dish> findAll();

    // 新增菜品
    @Insert("INSERT INTO dish(merchant_id, category_id, name, image, price, status) " +
            "VALUES(#{merchantId}, #{categoryId}, #{name}, #{image}, #{price}, #{status})")
    int add(Dish dish);

    // 修改菜品
    @Update("UPDATE dish SET name=#{name}, price=#{price}, status=#{status}, image=#{image} WHERE id=#{id}")
    int update(Dish dish);

    // 删除菜品
    @Delete("DELETE FROM dish WHERE id=#{id}")
    int delete(Long id);

    // 根据ID查询
    @Select("SELECT * FROM dish WHERE id=#{id}")
    Dish getById(Long id);

    @Select("SELECT d.* FROM dish d JOIN package_dish pd ON d.id=pd.dish_id WHERE pd.package_id=#{packageId}")
    List<Dish> selectByPackageId(Long packageId);

    // 分页查询
    @Select("<script>" +
            "SELECT * FROM dish " +
            "<where>" +
            "   <if test='name != null and name != \"\"'>" +
            "       AND name LIKE CONCAT('%', #{name}, '%')" +
            "   </if>" +
            "   <if test='status != null'>" +
            "       AND status = #{status}" +
            "   </if>" +
            "</where>" +
            "</script>")
    List<Dish> pageList(@Param("name") String name,
                        @Param("status") Integer status);

    // ===================== 【模块六权限】商家只能查询自己的菜品 =====================
    @Select("SELECT * FROM dish WHERE merchant_id = #{merchantId}")
    List<Dish> findByMerchantId(@Param("merchantId") Long merchantId);

    // ===================== 【模块六权限】商家分页查询自己的菜品 =====================
    @Select("<script>" +
            "SELECT * FROM dish " +
            "<where>" +
            "   merchant_id = #{merchantId} " +
            "   <if test='name != null and name != \"\"'>" +
            "       AND name LIKE CONCAT('%', #{name}, '%')" +
            "   </if>" +
            "   <if test='status != null'>" +
            "       AND status = #{status}" +
            "   </if>" +
            "</where>" +
            "</script>")
    List<Dish> pageListByMerchantId(
            @Param("merchantId") Long merchantId,
            @Param("name") String name,
            @Param("status") Integer status);

    // 根据口味关键词搜索菜品
    @Select("<script>" +
            "SELECT * FROM dish WHERE status = 1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "   AND name LIKE CONCAT('%', #{keyword}, '%')" +
            "</if>" +
            "</script>")
    List<Dish> searchByKeyword(@Param("keyword") String keyword);
}