package com.campusai.controller;


import com.campusai.common.Result;
import com.campusai.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/report")
public class ReportController {

    @Resource
    private ReportService reportService;

    @GetMapping("/export-monthly-operation")
    public void exportMonthlyOperationReport(
            @RequestParam(required = false) String month,
            HttpServletResponse response) {
        try {
            if (month == null || month.trim().isEmpty()) {
                java.time.YearMonth current = java.time.YearMonth.now();
                month = current.toString();
            }
            System.out.println("开始导出月度运营报表，月份: " + month);
            reportService.exportMonthlyOperationReport(month, response);
        } catch (Exception e) {
            System.err.println("导出月度运营报表失败: " + e.getMessage());
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/export-activity-registration")
    public void exportActivityRegistrationReport(HttpServletResponse response) {
        try {
            System.out.println("开始导出活动报名统计报表");
            reportService.exportActivityRegistrationReport(response);
        } catch (Exception e) {
            System.err.println("导出活动报名统计报表失败: " + e.getMessage());
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
