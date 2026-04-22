package com.campusai.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysUser {
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String phone;
    private String email;
    private String avatar;
    private Integer status;
    private Long merchantId;
    private Integer type;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
