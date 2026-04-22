package com.campusai.service.impl;

import com.campusai.mapper.StatMapper;
import com.campusai.service.StatService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.*;

@Service
public class StatServiceImpl implements StatService {

    @Resource
    private StatMapper statMapper;

    @Override
    public List<Map<String, Object>> getUserRegisterTrend() {
        List<Map<String, Object>> result = statMapper.findUserRegisterTrend();
        List<Map<String, Object>> completeData = new ArrayList<>();
        
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, -29);
        
        for (int i = 0; i < 30; i++) {
            String dateStr = String.format("%04d-%02d-%02d",
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH) + 1,
                    calendar.get(Calendar.DAY_OF_MONTH));
            
            Map<String, Object> dayData = new HashMap<>();
            dayData.put("date", dateStr);
            dayData.put("count", 0);
            
            for (Map<String, Object> item : result) {
                String dbDate = item.get("date").toString();
                if (dbDate.equals(dateStr)) {
                    dayData.put("count", item.get("count"));
                    break;
                }
            }
            
            completeData.add(dayData);
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }
        
        return completeData;
    }

    @Override
    public List<Map<String, Object>> getMerchantOrderStat() {
        List<Map<String, Object>> result = statMapper.findMerchantOrderStat();
        if (result == null || result.isEmpty()) {
            Map<String, Object> empty = new HashMap<>();
            empty.put("merchantName", "暂无数据");
            empty.put("orderCount", 0);
            result = new ArrayList<>();
            result.add(empty);
        }
        return result;
    }

    @Override
    public List<Map<String, Object>> getRoomTimeUsage() {
        return statMapper.findRoomTimeUsage();
    }

    @Override
    public List<Map<String, Object>> getActivityHotRank() {
        return statMapper.findActivityHotRank();
    }

    @Override
    public Map<String, Object> getOverviewData() {
        Map<String, Object> data = statMapper.findOverviewData();
        if (data == null) {
            data = new HashMap<>();
            data.put("totalUsers", 0);
            data.put("totalMerchants", 0);
            data.put("totalActivities", 0);
            data.put("totalReservations", 0);
            data.put("totalDishes", 0);
            data.put("totalRegistrations", 0);
        }
        return data;
    }
}
