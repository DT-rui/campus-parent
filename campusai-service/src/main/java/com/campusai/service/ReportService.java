package com.campusai.service;

import com.campusai.entity.ActivityRegistrationReport;
import com.campusai.entity.MonthlyOperationReport;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface ReportService {

    void exportMonthlyOperationReport(String month, HttpServletResponse response) throws IOException;

    void exportActivityRegistrationReport(HttpServletResponse response) throws IOException;
}