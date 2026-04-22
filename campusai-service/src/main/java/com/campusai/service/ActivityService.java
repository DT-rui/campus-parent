package com.campusai.service;
import com.campusai.entity.Activity;
import com.campusai.entity.ActivityRegistrationVO;
import java.util.List;

public interface ActivityService {
    // 发布活动
    boolean publishActivity(Activity activity);
    // 查询活动列表（用于生成静态页）
    List<Activity> getHotActivities();
    // 查询活动详情（用于生成静态页）
    Activity getActivityDetail(Long id);
    // 报名活动
    boolean registerActivity(Long activityId, Long userId);
    boolean updateActivityStatus(Long id, Integer status);
    boolean deleteActivity(Long id);
    List<ActivityRegistrationVO> getUserRegistrations(Long userId);

    // 根据关键字搜索活动
    List<Activity> searchByKeyword(String keyword);
}
