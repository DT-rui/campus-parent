package com.campusai.service;

import com.campusai.entity.SysUser;

public interface SysUserService {
    SysUser findByUsername(String username);
    SysUser findById(Long id);
    boolean add(SysUser user);
    boolean update(SysUser user);
    boolean delete(Long id);
    boolean updatePassword(Long id, String oldPassword, String newPassword);
}
