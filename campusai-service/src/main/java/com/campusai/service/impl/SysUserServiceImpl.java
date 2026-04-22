package com.campusai.service.impl;

import com.campusai.entity.SysUser;
import com.campusai.mapper.SysUserMapper;
import com.campusai.service.SysUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Service
public class SysUserServiceImpl implements SysUserService {

    @Resource
    private SysUserMapper sysUserMapper;

    @Override
    public SysUser findByUsername(String username) {
        return sysUserMapper.findByUsername(username);
    }

    @Override
    public SysUser findById(Long id) {
        return sysUserMapper.findById(id);
    }

    @Override
    @Transactional
    public boolean add(SysUser user) {
        user.setPassword(encryptPassword(user.getPassword()));
        return sysUserMapper.insert(user) > 0;
    }

    @Override
    @Transactional
    public boolean update(SysUser user) {
        return sysUserMapper.update(user) > 0;
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        return sysUserMapper.delete(id) > 0;
    }

    @Override
    @Transactional
    public boolean updatePassword(Long id, String oldPassword, String newPassword) {
        SysUser user = sysUserMapper.findById(id);
        if (user == null || !user.getPassword().equals(encryptPassword(oldPassword))) {
            return false;
        }
        return sysUserMapper.updatePassword(id, encryptPassword(newPassword)) > 0;
    }

    private String encryptPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("加密失败", e);
        }
    }
}
