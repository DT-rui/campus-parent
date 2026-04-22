package com.campusai.controller;

import com.campusai.common.JwtUtils;
import com.campusai.common.Result;
import com.campusai.service.AiAssistantService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiAssistantController {

    @Resource
    private AiAssistantService aiAssistantService;

    // 智能客服问答
    @PostMapping("/ask")
    public Result askQuestion(@RequestBody Map<String, String> params) {
        try {
            String question = params.get("question");
            if (question == null || question.trim().isEmpty()) {
                return Result.error("请输入问题");
            }
            String answer = aiAssistantService.askQuestion(question);
            return Result.success(answer);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("问答失败：" + e.getMessage());
        }
    }

    // 菜品智能推荐
    @GetMapping("/recommend-dish")
    public Result recommendDish(HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            Long userId = JwtUtils.getUserIdFromToken(token);
            if (userId == null) {
                return Result.error("请先登录");
            }
            String recommendation = aiAssistantService.recommendDish(userId);
            return Result.success(recommendation);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("推荐失败：" + e.getMessage());
        }
    }

    // 营养健康分析
    @GetMapping("/nutrition-analysis")
    public Result nutritionAnalysis(HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            Long userId = JwtUtils.getUserIdFromToken(token);
            if (userId == null) {
                return Result.error("请先登录");
            }
            String analysis = aiAssistantService.analyzeNutrition(userId);
            return Result.success(analysis);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("分析失败：" + e.getMessage());
        }
    }

    // 排课冲突检测
    @PostMapping("/check-conflict")
    public Result checkConflict(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            Long userId = JwtUtils.getUserIdFromToken(token);
            if (userId == null) {
                return Result.error("请先登录");
            }
            
            Long seatId = Long.valueOf(params.get("seatId").toString());
            String startTime = (String) params.get("startTime");
            String endTime = (String) params.get("endTime");
            
            String result = aiAssistantService.checkScheduleConflict(userId, seatId, startTime, endTime);
            return Result.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("检测失败：" + e.getMessage());
        }
    }

    // 活动智能摘要
    @GetMapping("/activity-summary/{activityId}")
    public Result activitySummary(@PathVariable Long activityId) {
        try {
            String summary = aiAssistantService.generateActivitySummary(activityId);
            return Result.success(summary);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("生成摘要失败：" + e.getMessage());
        }
    }

    // 根据口味推荐菜品
    @PostMapping("/recommend-by-taste")
    public Result recommendByTaste(@RequestBody Map<String, String> params) {
        try {
            String taste = params.get("taste");
            if (taste == null || taste.trim().isEmpty()) {
                return Result.error("请输入口味偏好（如：辣、甜、清淡）");
            }
            String recommendation = aiAssistantService.recommendDishByTaste(taste);
            return Result.success(recommendation);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("推荐失败：" + e.getMessage());
        }
    }

    // 菜品营养分析
    @PostMapping("/nutrition-dish")
    public Result nutritionDish(@RequestBody Map<String, String> params) {
        try {
            String dishName = params.get("dishName");
            if (dishName == null || dishName.trim().isEmpty()) {
                return Result.error("请输入菜品名称");
            }
            String analysis = aiAssistantService.analyzeDishNutrition(dishName);
            return Result.success(analysis);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("分析失败：" + e.getMessage());
        }
    }
}
