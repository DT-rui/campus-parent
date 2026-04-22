package com.campusai.service.impl;

import com.campusai.entity.ActivityRegistrationReport;
import com.campusai.entity.MonthlyOperationReport;
import com.campusai.mapper.ReportMapper;
import com.campusai.service.ReportService;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class ReportServiceImpl implements ReportService {

    @Resource
    private ReportMapper reportMapper;

    @Override
    public void exportMonthlyOperationReport(String month, HttpServletResponse response) throws IOException {
        System.out.println("导出月度报表，月份: " + month);
        List<MonthlyOperationReport> reportList = reportMapper.findMonthlyOperationReport(month);
        System.out.println("查询到数据条数: " + (reportList == null ? 0 : reportList.size()));

        if (reportList == null) {
            reportList = new ArrayList<>();
        }

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("月度运营报表");

        Row headerRow = sheet.createRow(0);
        String[] headers = {"商家名称", "总营收(元)", "订单数量"};
        for (int i = 0; i < headers.length; i++) {
            headerRow.createCell(i).setCellValue(headers[i]);
        }

        int rowNum = 1;
        for (MonthlyOperationReport report : reportList) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(report.getMerchantName() != null ? report.getMerchantName() : "");
            row.createCell(1).setCellValue(report.getTotalRevenue() != null ? report.getTotalRevenue().doubleValue() : 0);
            row.createCell(2).setCellValue(report.getOrderCount() != null ? report.getOrderCount() : 0);
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.setColumnWidth(i, 25 * 256);
        }

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        String fileName = URLEncoder.encode("月度运营报表_" + month + ".xlsx", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename*=UTF-8''" + fileName);

        try (OutputStream os = response.getOutputStream()) {
            workbook.write(os);
            os.flush();
            System.out.println("Excel导出成功");
        } finally {
            workbook.close();
        }
    }

    @Override
    public void exportActivityRegistrationReport(HttpServletResponse response) throws IOException {
        List<ActivityRegistrationReport> reportList = reportMapper.findActivityRegistrationReport();
        System.out.println("活动报名报表数据条数: " + (reportList == null ? 0 : reportList.size()));

        if (reportList == null) {
            reportList = new ArrayList<>();
        }

        try {
            // 获取 Logo 文件路径
            java.net.URL logoUrl = getClass().getClassLoader().getResource("templates/logo.png");
            String logoPath = logoUrl != null ? logoUrl.getPath() : "";
            System.out.println("Logo 路径: " + logoPath);

            InputStream jasperStream = getClass().getClassLoader().getResourceAsStream("templates/activity_report.jrxml");
            if (jasperStream == null) {
                throw new IOException("找不到 JasperReports 模板文件: templates/activity_report.jrxml");
            }

            JasperReport jasperReport = JasperCompileManager.compileReport(jasperStream);

            Map<String, Object> parameters = new HashMap<>();
            parameters.put("exportDate", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
            parameters.put("logoPath", logoPath);

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(reportList);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            response.setContentType("application/pdf");
            String fileName = URLEncoder.encode("活动报名统计报表.pdf", "UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename*=UTF-8''" + fileName);

            try (OutputStream os = response.getOutputStream()) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, os);
                os.flush();
                System.out.println("PDF导出成功");
            }
        } catch (JRException e) {
            System.err.println("JasperReports 导出失败: " + e.getMessage());
            e.printStackTrace();
            throw new IOException("PDF导出失败: " + e.getMessage(), e);
        }
    }
}