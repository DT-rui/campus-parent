package com.campusai.entity;

import lombok.Data;

@Data
public class SysMenu {
    private Long id;
    private String menuCode;
    private String menuName;
    private String url;
    private String icon;
    private Long parentId;
    private Integer sortOrder;
    private Integer type;
    private String permission;
    private Integer status;
}
