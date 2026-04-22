package com.campusai.job;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class ImageCleanupTask {

    // 每天凌晨 2 点执行
    @Scheduled(cron = "0 0 2 * * ?")
    public void cleanInvalidImages() {
        System.out.println("执行定时任务：清理无效图片...");
//// 测试：每3秒执行一次
//      @Scheduled(fixedRate = 15000)
//      public void cleanImages() {
//          System.out.println("【定时任务】正在清理无效图片...");
        // 你的图片上传目录（对应 webapp/upload）
        String uploadPath = "campusai-web/src/main/webapp/upload/";
        File dir = new File(uploadPath);

        if (dir.exists()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    // 删除 24 小时未修改的无效图片
                    long expireTime = 24 * 60 * 60 * 1000; // 24小时
                    if (System.currentTimeMillis() - file.lastModified() > expireTime) {
                        file.delete();
                        System.out.println("删除无效图片：" + file.getName());
                    }
                }
            }
        }
    }
}