package com.campusai.mapper;

import com.campusai.entity.SysRole;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface SysRoleMapper {
    List<SysRole> findByUserId(@Param("userId") Long userId);
    List<SysRole> findAll();
    int insert(SysRole role);
    int update(SysRole role);
    int delete(@Param("id") Long id);
}
