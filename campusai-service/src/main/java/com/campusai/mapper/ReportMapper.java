package com.campusai.mapper;

import com.campusai.entity.ActivityRegistrationReport;
import com.campusai.entity.MonthlyOperationReport;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface ReportMapper {

    @Select("SELECT " +
            "m.name AS merchantName, " +
            "COALESCE(SUM(o.total_price), 0) AS totalRevenue, " +
            "COUNT(o.id) AS orderCount " +
            "FROM merchant m " +
            "LEFT JOIN order_info o ON m.id = o.merchant_id " +
            "WHERE DATE_FORMAT(o.create_time, '%Y-%m') = #{month} OR o.create_time IS NULL " +
            "GROUP BY m.id, m.name " +
            "ORDER BY totalRevenue DESC")
    List<MonthlyOperationReport> findMonthlyOperationReport(@Param("month") String month);

    @Select("SELECT " +
            "a.id AS activityId, " +
            "a.name AS activityName, " +
            "COUNT(ar.id) AS registrationCount, " +
            "CASE a.type " +
            "WHEN 1 THEN '学术讲座' " +
            "WHEN 2 THEN '文艺演出' " +
            "WHEN 3 THEN '体育竞赛' " +
            "WHEN 4 THEN '社团活动' " +
            "ELSE '其他' END AS activityType, " +
            "CASE a.status " +
            "WHEN 1 THEN '草稿' " +
            "WHEN 2 THEN '已发布' " +
            "WHEN 3 THEN '已结束' " +
            "WHEN 4 THEN '已取消' " +
            "ELSE '未知' END AS activityStatus " +
            "FROM activity a " +
            "LEFT JOIN activity_registration ar ON a.id = ar.activity_id " +
            "GROUP BY a.id, a.name, a.type, a.status " +
            "ORDER BY registrationCount DESC")
    List<ActivityRegistrationReport> findActivityRegistrationReport();
}
