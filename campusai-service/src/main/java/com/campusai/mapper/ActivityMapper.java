package com.campusai.mapper;
import com.campusai.entity.Activity;
import com.campusai.entity.ActivityRegistration;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ActivityMapper {
    // 新增活动
    @Insert("INSERT INTO activity(name, type, start_time, end_time, cover_image, content, status) " +
            "VALUES(#{name}, #{type}, #{startTime}, #{endTime}, #{coverImage}, #{content}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Activity activity);

    // 查询所有活动（分页用）
    @Select("SELECT * FROM activity ORDER BY id DESC")
    List<Activity> selectList();

    // 根据ID查询活动详情
    @Select("SELECT * FROM activity WHERE id = #{id}")
    Activity selectById(Long id);

    // 更新活动状态
    @Update("UPDATE activity SET status = #{status} WHERE id = #{id}")
    int updateStatus(Long id, Integer status);

    // 删除活动
    @Delete("DELETE FROM activity WHERE id = #{id}")
    int deleteById(Long id);

    // 根据关键字搜索活动
    @Select("<script>SELECT * FROM activity WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{keyword}, '%') OR content LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY id DESC LIMIT 20</script>")
    List<Activity> searchByKeyword(@Param("keyword") String keyword);

    // 根据活动ID查询报名记录
    @Select("SELECT * FROM activity_registration WHERE activity_id = #{activityId}")
    List<ActivityRegistration> selectRegistrationsByActivityId(@Param("activityId") Long activityId);
}
