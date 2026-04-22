package com.campusai.service;

import java.util.List;
import java.util.Map;

public interface StatService {

    List<Map<String, Object>> getUserRegisterTrend();

    List<Map<String, Object>> getMerchantOrderStat();

    List<Map<String, Object>> getRoomTimeUsage();

    List<Map<String, Object>> getActivityHotRank();

    Map<String, Object> getOverviewData();
}
