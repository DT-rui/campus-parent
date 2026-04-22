package com.campusai.service.impl;

import com.campusai.mapper.SysMenuMapper;
import com.campusai.service.SysMenuService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class SysMenuServiceImpl implements SysMenuService {

    @Resource
    private SysMenuMapper sysMenuMapper;

    @Override
    public List<String> findPermissionsByUserId(Long userId) {
        return sysMenuMapper.findPermissionsByUserId(userId);
    }

    @Override
    public List<String> findPermissionsByRoleIds(List<Long> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) {
            return Collections.emptyList();
        }
        return sysMenuMapper.findPermissionsByRoleIds(roleIds);
    }
}
