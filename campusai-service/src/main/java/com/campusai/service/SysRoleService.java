package com.campusai.service;

import com.campusai.entity.SysRole;
import java.util.List;

public interface SysRoleService {
    List<SysRole> findByUserId(Long userId);
    List<SysRole> findAll();
    boolean add(SysRole role);
    boolean update(SysRole role);
    boolean delete(Long id);
    boolean assignRoles(Long userId, List<Long> roleIds);
}
