package com.campusai.entity;

import lombok.Data;

@Data
public class SysRole {
    private Long id;
    private String roleCode;
    private String roleName;
    private String description;
    private Integer status;
}
