package com.campusai.mapper;

import com.campusai.entity.OrderInfo;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface OrderInfoMapper {

    @Select("SELECT o.*, " +
            "m.name AS merchantName, " +
            "u.username " +
            "FROM order_info o " +
            "LEFT JOIN merchant m ON o.merchant_id = m.id " +
            "LEFT JOIN user u ON o.user_id = u.id " +
            "ORDER BY o.create_time DESC")
    List<OrderInfo> findAll();

    @Select("SELECT o.*, " +
            "m.name AS merchantName, " +
            "u.username " +
            "FROM order_info o " +
            "LEFT JOIN merchant m ON o.merchant_id = m.id " +
            "LEFT JOIN user u ON o.user_id = u.id " +
            "WHERE o.id = #{id}")
    OrderInfo findById(@Param("id") Long id);

    @Select("SELECT COUNT(*) FROM order_info")
    int count();

    @Select("<script>" +
            "SELECT o.*, " +
            "m.name AS merchantName, " +
            "u.username " +
            "FROM order_info o " +
            "LEFT JOIN merchant m ON o.merchant_id = m.id " +
            "LEFT JOIN user u ON o.user_id = u.id " +
            "<where>" +
            "   <if test='merchantName != null and merchantName != \"\"'>" +
            "       AND m.name LIKE CONCAT('%', #{merchantName}, '%')" +
            "   </if>" +
            "</where>" +
            "ORDER BY o.create_time DESC" +
            "</script>")
    List<OrderInfo> findByMerchantName(@Param("merchantName") String merchantName);

    @Select("SELECT o.*, " +
            "m.name AS merchantName, " +
            "u.username " +
            "FROM order_info o " +
            "LEFT JOIN merchant m ON o.merchant_id = m.id " +
            "LEFT JOIN user u ON o.user_id = u.id " +
            "WHERE o.user_id = #{userId} " +
            "ORDER BY o.create_time DESC LIMIT 20")
    List<OrderInfo> selectByUserId(Long userId);
}
