package com.campusai.mapper;

import com.campusai.entity.Merchant;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface MerchantMapper {

    // 查询所有商家
    @Select("SELECT * FROM merchant")
    List<Merchant> list();

    // 新增商家（默认状态0：待审核）
    @Insert("INSERT INTO merchant(user_id, name, address, phone, status) " +
            "VALUES(#{userId}, #{name}, #{address}, #{phone}, #{status})")
    int add(Merchant merchant);

    // 修改商家
    @Update("UPDATE merchant SET name=#{name}, address=#{address}, phone=#{phone} WHERE id=#{id}")
    int update(Merchant merchant);

    // 商家审核（修改状态）
    @Update("UPDATE merchant SET status=#{status} WHERE id=#{id}")
    int audit(@Param("id") Long id, @Param("status") Integer status);

    // ================== 模块六权限所需：分页查询 ==================
    @Select("<script>"
            + "SELECT * FROM merchant "
            + "<where>"
            + "   <if test='name != null and name != \"\"'>"
            + "       AND name LIKE CONCAT('%', #{name}, '%')"
            + "   </if>"
            + "   <if test='status != null'>"
            + "       AND status = #{status}"
            + "   </if>"
            + "</where>"
            + "</script>")
    List<Merchant> pageList(@Param("name") String name,
                            @Param("status") Integer status);

    // ================== 模块六权限所需：根据ID查询 ==================
    @Select("SELECT * FROM merchant WHERE id=#{id}")
    Merchant getById(@Param("id") Long id);

    @Select("SELECT * FROM merchant WHERE id = #{id}")
    Merchant selectById(Long id);

}