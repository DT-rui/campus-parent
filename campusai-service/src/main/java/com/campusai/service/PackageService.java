package com.campusai.service;

import com.campusai.entity.Package;
import com.github.pagehelper.PageInfo;
import java.util.List;

public interface PackageService {
    // 新增套餐+绑定菜品
    void addPackage(Package pkg, List<Long> dishIds);

    // 分页查询套餐列表
    PageInfo<Package> getPackagePage(int pageNum, int pageSize);

    // 查询套餐详情
    Package getById(Long id);

    // 更新套餐状态
    void updateStatus(Long id, Integer status);

    // 更新套餐+菜品
    void updatePackage(Package pkg, List<Long> dishIds);

    // 删除套餐
    void deletePackage(Long id);
}