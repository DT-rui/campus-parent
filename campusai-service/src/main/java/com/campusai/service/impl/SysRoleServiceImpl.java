package com.campusai.service.impl;

import com.campusai.entity.SysRole;
import com.campusai.mapper.SysRoleMapper;
import com.campusai.mapper.SysUserRoleMapper;
import com.campusai.service.SysRoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class SysRoleServiceImpl implements SysRoleService {

    @Resource
    private SysRoleMapper sysRoleMapper;

    @Resource
    private SysUserRoleMapper sysUserRoleMapper;

    @Override
    public List<SysRole> findByUserId(Long userId) {
        return sysRoleMapper.findByUserId(userId);
    }

    @Override
    public List<SysRole> findAll() {
        return sysRoleMapper.findAll();
    }

    @Override
    @Transactional
    public boolean add(SysRole role) {
        return sysRoleMapper.insert(role) > 0;
    }

    @Override
    @Transactional
    public boolean update(SysRole role) {
        return sysRoleMapper.update(role) > 0;
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        return sysRoleMapper.delete(id) > 0;
    }

    @Override
    @Transactional
    public boolean assignRoles(Long userId, List<Long> roleIds) {
        sysUserRoleMapper.deleteByUserId(userId);
        if (roleIds != null && !roleIds.isEmpty()) {
            return sysUserRoleMapper.batchInsert(userId, roleIds) > 0;
        }
        return true;
    }
}
