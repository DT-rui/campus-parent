package com.campusai.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class MonthlyOperationReport {
    private String merchantName;
    private BigDecimal totalRevenue;
    private Integer orderCount;
}
