package com.campusai.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Dish {
    private Long id;
    private Long merchantId;
    private Long categoryId;
    private String name;
    private String image;
    private BigDecimal price;
    private Integer status;
    private LocalDateTime createTime;
}