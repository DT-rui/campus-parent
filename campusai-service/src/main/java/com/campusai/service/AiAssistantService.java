package com.campusai.service;


public interface AiAssistantService {
    // 智能客服问答
    String askQuestion(String question);
    
    // 菜品智能推荐
    String recommendDish(Long userId);
    
    // 营养健康分析
    String analyzeNutrition(Long userId);
    
    // 排课冲突检测
    String checkScheduleConflict(Long userId, Long seatId, String startTime, String endTime);
    
    // 活动智能摘要
    String generateActivitySummary(Long activityId);
    
    // 根据口味推荐菜品
    String recommendDishByTaste(String taste);
    
    // 菜品营养分析
    String analyzeDishNutrition(String dishName);
}
