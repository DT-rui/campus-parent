package com.campusai.service;

import java.util.List;

public interface SysMenuService {
    List<String> findPermissionsByUserId(Long userId);
    List<String> findPermissionsByRoleIds(List<Long> roleIds);
}
