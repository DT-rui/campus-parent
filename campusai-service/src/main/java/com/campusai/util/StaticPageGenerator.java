package com.campusai.util;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.Version;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

@Component
public class StaticPageGenerator {
    private static final String STATIC_DIR = "F:/campusai-parent/campusai-parent/campusai-web/src/main/webapp/activity/";

    private Configuration freemarkerConfig;

    @PostConstruct
    public void init() {
        freemarkerConfig = new Configuration(new Version("2.3.31"));
        freemarkerConfig.setClassForTemplateLoading(getClass(), "/templates");
        freemarkerConfig.setDefaultEncoding("UTF-8");
        
        // 确保静态资源目录存在
        File dir = new File(STATIC_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    // 生成热门活动列表页
    public void generateHotListPage(Object activities) {
        try {
            Template template = freemarkerConfig.getTemplate("hot_activity_list.ftl");
            Map<String, Object> data = new HashMap<>();
            data.put("activities", activities);
            // 输出到静态文件
            Writer out = new FileWriter(new File(STATIC_DIR + "hot_list.html"));
            template.process(data, out);
            out.flush();
            out.close();
            System.out.println("✅ 热门活动列表页生成成功：" + STATIC_DIR + "hot_list.html");
        } catch (Exception e) {
            System.err.println("❌ 热门活动列表页生成失败：" + e.getMessage());
        }
    }

    // 生成活动详情页
    public void generateDetailPage(Object activity) {
        try {
            Template template = freemarkerConfig.getTemplate("activity_detail.ftl");
            Map<String, Object> data = new HashMap<>();
            data.put("act", activity);
            // 输出到静态文件
            Writer out = new FileWriter(new File(STATIC_DIR + "detail_" + ((com.campusai.entity.Activity)activity).getId() + ".html"));
            template.process(data, out);
            out.flush();
            out.close();
            System.out.println("✅ 活动详情页生成成功：" + STATIC_DIR + "detail_" + ((com.campusai.entity.Activity)activity).getId() + ".html");
        } catch (Exception e) {
            System.err.println("❌ 活动详情页生成失败：" + e.getMessage());
        }
    }
}
