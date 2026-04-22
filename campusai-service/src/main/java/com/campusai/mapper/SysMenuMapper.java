package com.campusai.mapper;

import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface SysMenuMapper {
    List<String> findPermissionsByUserId(@Param("userId") Long userId);
    List<String> findPermissionsByRoleIds(@Param("roleIds") List<Long> roleIds);
}
