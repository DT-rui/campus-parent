package com.campusai.service.impl;

import com.campusai.entity.Activity;
import com.campusai.entity.ActivityRegistration;
import com.campusai.entity.ActivityRegistrationVO;
import com.campusai.mapper.ActivityMapper;
import com.campusai.mapper.ActivityRegistrationMapper;
import com.campusai.service.ActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivityServiceImpl implements ActivityService {

    @Resource
    private ActivityMapper activityMapper;

    @Resource
    private ActivityRegistrationMapper registrationMapper;

    @Override
    @Transactional
    public boolean publishActivity(Activity activity) {
        activity.setStatus(2);
        return activityMapper.insert(activity) > 0;
    }

    @Override
    public List<Activity> getHotActivities() {
        return activityMapper.selectList().stream().limit(10).collect(Collectors.toList());
    }

    @Override
    public Activity getActivityDetail(Long id) {
        return activityMapper.selectById(id);
    }

    @Override
    @Transactional
    public boolean registerActivity(Long activityId, Long userId) {
        if (registrationMapper.checkRepeat(activityId, userId) > 0) {
            throw new RuntimeException("请勿重复报名");
        }
        ActivityRegistration reg = new ActivityRegistration();
        reg.setActivityId(activityId);
        reg.setUserId(userId);
        return registrationMapper.insert(reg) > 0;
    }

    @Override
    @Transactional
    public boolean updateActivityStatus(Long id, Integer status) {
        return activityMapper.updateStatus(id, status) > 0;
    }

    @Override
    public boolean deleteActivity(Long id) {
        return activityMapper.deleteById(id) > 0;
    }

    @Override
    public List<ActivityRegistrationVO> getUserRegistrations(Long userId) {
        return registrationMapper.findByUserId(userId);
    }

    @Override
    public List<Activity> searchByKeyword(String keyword) {
        return activityMapper.searchByKeyword(keyword);
    }
}
