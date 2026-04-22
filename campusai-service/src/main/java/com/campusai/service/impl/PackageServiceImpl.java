package com.campusai.service.impl;

import com.campusai.entity.Package;
import com.campusai.entity.PackageDish;
import com.campusai.mapper.PackageMapper;
import com.campusai.service.PackageService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class PackageServiceImpl implements PackageService {

    @Resource
    private PackageMapper packageMapper;

    @Override
    @Transactional
    public void addPackage(Package pkg, List<Long> dishIds) {
        pkg.setStatus(1);
        packageMapper.insert(pkg);
        Long packageId = pkg.getId();

        List<PackageDish> list = new ArrayList<>();
        for (Long dishId : dishIds) {
            PackageDish pd = new PackageDish();
            pd.setPackageId(packageId);
            pd.setDishId(dishId);
            list.add(pd);
        }
        packageMapper.insertPackageDishBatch(list);
    }

    @Override
    public PageInfo<Package> getPackagePage(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Package> list = packageMapper.selectPage();
        return new PageInfo<>(list);
    }

    @Override
    public Package getById(Long id) {
        return packageMapper.selectById(id);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        packageMapper.updateStatus(id, status);
    }

    @Override
    @Transactional
    public void updatePackage(Package pkg, List<Long> dishIds) {
        packageMapper.update(pkg);
        packageMapper.deletePackageDishByPackageId(pkg.getId());

        List<PackageDish> list = new ArrayList<>();
        for (Long dishId : dishIds) {
            PackageDish pd = new PackageDish();
            pd.setPackageId(pkg.getId());
            pd.setDishId(dishId);
            list.add(pd);
        }
        packageMapper.insertPackageDishBatch(list);
    }

    @Override
    @Transactional
    public void deletePackage(Long id) {
        packageMapper.deletePackageDishByPackageId(id);
        packageMapper.deleteById(id);
    }
}