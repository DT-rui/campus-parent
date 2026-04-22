package com.campusai.entity;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Merchant {
    private Long id;
    private Long userId;
    private String name;
    private String logo;
    private String address;
    private String phone;
    private Integer status;
    private LocalDateTime createTime;
}