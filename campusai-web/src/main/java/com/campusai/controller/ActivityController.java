package com.campusai.controller;

import com.campusai.common.JwtUtils;
import com.campusai.common.Result;
import com.campusai.entity.Activity;
import com.campusai.entity.ActivityRegistrationVO;
import com.campusai.mapper.ActivityRegistrationMapper;
import com.campusai.service.ActivityService;
import com.campusai.util.StaticPageGenerator;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/activity")
public class ActivityController {

    @Resource
    private ActivityService activityService;

    @Resource
    private StaticPageGenerator pageGenerator;

    @Resource
    private ActivityRegistrationMapper registrationMapper;

    @PostMapping("/publish")
    public Result publish(@RequestBody Activity activity, HttpServletRequest request) {
        try {
            boolean success = activityService.publishActivity(activity);
            if (success) {
                pageGenerator.generateHotListPage(activityService.getHotActivities());
                pageGenerator.generateDetailPage(activityService.getActivityDetail(activity.getId()));
                return Result.success("活动发布成功，静态页已生成");
            }
            return Result.error("发布失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("发布异常：" + e.getMessage());
        }
    }

    @PostMapping("/register")
    public Result register(@RequestParam Long activityId, HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            Long userId = JwtUtils.getUserIdFromToken(token);
            if (userId == null) {
                return Result.error("请先登录");
            }
            boolean success = activityService.registerActivity(activityId, userId);
            if (success) {
                return Result.success("报名成功");
            }
            return Result.error("报名失败");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("报名异常：" + e.getMessage());
        }
    }

    @GetMapping("/hot/list")
    public Result getHotList() {
        List<Activity> list = activityService.getHotActivities();
        return Result.success(list);
    }

    @GetMapping("/detail/{id}")
    public Result getDetail(@PathVariable Long id) {
        Activity detail = activityService.getActivityDetail(id);
        return Result.success(detail);
    }

    @GetMapping("/my-registrations")
    public Result getMyRegistrations(HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            Long userId = JwtUtils.getUserIdFromToken(token);
            if (userId == null) {
                return Result.error("请先登录");
            }
            List<ActivityRegistrationVO> list = activityService.getUserRegistrations(userId);
            return Result.success(list);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @GetMapping("/is-registered")
    public Result isRegistered(@RequestParam Long activityId, HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            Long userId = JwtUtils.getUserIdFromToken(token);
            if (userId == null) {
                return Result.success(false);
            }
            int count = registrationMapper.checkRepeat(activityId, userId);
            return Result.success(count > 0);
        } catch (Exception e) {
            return Result.success(false);
        }
    }

    @GetMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        try {
            boolean success = activityService.deleteActivity(id);
            if (success) {
                return Result.success("删除成功");
            }
            return Result.error("删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除异常：" + e.getMessage());
        }
    }

    @GetMapping("/search")
    public Result search(@RequestParam(required = false) String keyword) {
        try {
            List<Activity> list = activityService.searchByKeyword(keyword);
            return Result.success(list);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("搜索失败：" + e.getMessage());
        }
    }
}
