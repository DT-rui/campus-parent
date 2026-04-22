package com.campusai.controller;

import com.campusai.common.Result;
import com.campusai.service.StatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api/stat")
public class StatController {

    @Resource
    private StatService statService;

    @GetMapping("/user-register-trend")
    public Result getUserRegisterTrend() {
        return Result.success(statService.getUserRegisterTrend());
    }

    @GetMapping("/merchant-order-stat")
    public Result getMerchantOrderStat() {
        return Result.success(statService.getMerchantOrderStat());
    }

    @GetMapping("/room-time-usage")
    public Result getRoomTimeUsage() {
        return Result.success(statService.getRoomTimeUsage());
    }

    @GetMapping("/activity-hot-rank")
    public Result getActivityHotRank() {
        return Result.success(statService.getActivityHotRank());
    }

    @GetMapping("/overview")
    public Result getOverviewData() {
        return Result.success(statService.getOverviewData());
    }
}
