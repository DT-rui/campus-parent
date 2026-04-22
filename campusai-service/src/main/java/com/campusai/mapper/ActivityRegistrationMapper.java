package com.campusai.mapper;
import com.campusai.entity.ActivityRegistration;
import com.campusai.entity.ActivityRegistrationVO;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ActivityRegistrationMapper {
    @Insert("INSERT INTO activity_registration(activity_id, user_id) VALUES(#{activityId}, #{userId})")
    int insert(ActivityRegistration registration);

    @Select("SELECT COUNT(*) FROM activity_registration WHERE activity_id = #{activityId} AND user_id = #{userId}")
    int checkRepeat(@Param("activityId") Long activityId, @Param("userId") Long userId);

    @Select("SELECT ar.id, ar.activity_id AS activityId, ar.user_id AS userId, ar.register_time AS registerTime, " +
            "a.name AS activityName, a.type AS activityType, " +
            "a.start_time AS startTime, a.end_time AS endTime, a.status AS activityStatus " +
            "FROM activity_registration ar " +
            "LEFT JOIN activity a ON ar.activity_id = a.id " +
            "WHERE ar.user_id = #{userId} " +
            "ORDER BY ar.register_time DESC")
    List<ActivityRegistrationVO> findByUserId(@Param("userId") Long userId);
}
