package com.campusai.mapper;

import com.campusai.entity.SysUser;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface SysUserMapper {
    SysUser findByUsername(@Param("username") String username);
    SysUser findById(@Param("id") Long id);
    int insert(SysUser user);
    int update(SysUser user);
    int delete(@Param("id") Long id);
    List<SysUser> findAll();
    int updatePassword(@Param("id") Long id, @Param("password") String password);
}
