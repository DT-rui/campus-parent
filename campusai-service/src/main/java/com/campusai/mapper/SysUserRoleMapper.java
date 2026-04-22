package com.campusai.mapper;

import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface SysUserRoleMapper {
    List<Long> findRoleIdsByUserId(@Param("userId") Long userId);
    int deleteByUserId(@Param("userId") Long userId);
    int batchInsert(@Param("userId") Long userId, @Param("roleIds") List<Long> roleIds);
}
