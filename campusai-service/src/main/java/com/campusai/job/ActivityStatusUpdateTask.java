package com.campusai.job;
import com.campusai.entity.Activity;
import com.campusai.service.ActivityService;
import com.campusai.util.StaticPageGenerator;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class ActivityStatusUpdateTask {
    @Resource
    private ActivityService activityService;
    @Resource
    private StaticPageGenerator pageGenerator;

    // 每10分钟执行一次：检查报名截止的活动，更新状态并重新生成静态页
    @Scheduled(cron = "0 */10 * * * ?")
    public void updateExpiredActivities() {
        List<Activity> activities = activityService.getHotActivities();
        LocalDateTime now = LocalDateTime.now();
        for (Activity act : activities) {
            // 若活动状态为“报名中”且已结束
            if (act.getStatus() == 2 && act.getEndTime().isBefore(now)) {
                // 更新状态为“已结束”
                activityService.updateActivityStatus(act.getId(), 3);
                // 重新生成热门列表页和该活动详情页
                pageGenerator.generateHotListPage(activityService.getHotActivities());
                pageGenerator.generateDetailPage(activityService.getActivityDetail(act.getId()));
                System.out.println("✅ 活动【" + act.getName() + "】报名截止，状态已更新为已结束，静态页已刷新");
            }
        }
    }
}
