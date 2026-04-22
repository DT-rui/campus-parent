package com.campusai.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

public interface StatMapper {

    @Select("SELECT DATE(create_time) AS date, COUNT(*) AS count " +
            "FROM sys_user " +
            "WHERE type = 1 AND create_time >= DATE_SUB(CURDATE(), INTERVAL 30 DAY) " +
            "GROUP BY DATE(create_time) " +
            "ORDER BY date")
    List<Map<String, Object>> findUserRegisterTrend();

    @Select("SELECT IFNULL(m.name, CONCAT('商家', o.merchant_id)) AS merchantName, " +
            "COUNT(o.id) AS orderCount " +
            "FROM order_info o " +
            "LEFT JOIN merchant m ON o.merchant_id = m.id " +
            "GROUP BY o.merchant_id, m.name " +
            "ORDER BY orderCount DESC")
    List<Map<String, Object>> findMerchantOrderStat();

    @Select("SELECT sr.name AS roomName, " +
            "HOUR(r.start_time) AS hourSlot, " +
            "COUNT(r.id) AS useCount " +
            "FROM reservation r " +
            "JOIN seat s ON r.seat_id = s.id " +
            "JOIN study_room sr ON s.room_id = sr.id " +
            "WHERE r.status = 1 " +
            "GROUP BY sr.id, sr.name, HOUR(r.start_time) " +
            "ORDER BY sr.id, hourSlot")
    List<Map<String, Object>> findRoomTimeUsage();

    @Select("SELECT a.name AS activityName, COUNT(ar.id) AS registerCount " +
            "FROM activity_registration ar " +
            "JOIN activity a ON ar.activity_id = a.id " +
            "GROUP BY a.id, a.name " +
            "ORDER BY registerCount DESC " +
            "LIMIT 10")
    List<Map<String, Object>> findActivityHotRank();

    @Select("SELECT " +
            "(SELECT COUNT(*) FROM sys_user WHERE type = 1) AS totalUsers, " +
            "(SELECT COUNT(*) FROM merchant WHERE status = 1) AS totalMerchants, " +
            "(SELECT COUNT(*) FROM activity WHERE status = 2) AS totalActivities, " +
            "(SELECT COUNT(*) FROM reservation WHERE status = 1) AS totalReservations, " +
            "(SELECT COUNT(*) FROM dish WHERE status = 1) AS totalDishes, " +
            "(SELECT COUNT(*) FROM activity_registration) AS totalRegistrations, " +
            "(SELECT COUNT(*) FROM order_info) AS totalOrders")
    Map<String, Object> findOverviewData();
}
