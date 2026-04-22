package com.campusai.controller;

import com.campusai.common.Result;
import com.campusai.entity.Package;
import com.campusai.service.PackageService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/package")
public class PackageController {

    // 用@Resource和你现有DishController风格完全一致
    @Resource
    private PackageService packageService;

    /**
     * 新增套餐
     */
    @PostMapping("/add")
    public Result add(
            @RequestParam String name,
            @RequestParam BigDecimal price,
            @RequestParam Long merchantId,
            @RequestParam List<Long> dishIds) {
        Package pkg = new Package();
        pkg.setName(name);
        pkg.setPrice(price);
        pkg.setMerchantId(merchantId);
        packageService.addPackage(pkg, dishIds);
        return Result.success("添加成功");
    }

    /**
     * 分页查询套餐列表
     */
    @GetMapping("/list")
    public Result list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageInfo<Package> pageInfo = packageService.getPackagePage(pageNum, pageSize);
        return Result.success(pageInfo);
    }

    /**
     * 查询套餐详情（含关联菜品）
     */
    @GetMapping("/get/{id}")
    public Result get(@PathVariable Long id) {
        return Result.success(packageService.getById(id));
    }

    /**
     * 更新套餐状态（上架/下架）
     */
    @PostMapping("/updateStatus")
    public Result updateStatus(Long id, Integer status) {
        packageService.updateStatus(id, status);
        return Result.success("状态更新成功");
    }

    /**
     * 更新套餐信息
     */
    @PostMapping("/update")
    public Result update(
            @RequestParam Long id,
            @RequestParam String name,
            @RequestParam BigDecimal price,
            @RequestParam List<Long> dishIds) {
        Package pkg = new Package();
        pkg.setId(id);
        pkg.setName(name);
        pkg.setPrice(price);
        packageService.updatePackage(pkg, dishIds);
        return Result.success("修改成功");
    }

    /**
     * 删除套餐
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        packageService.deletePackage(id);
        return Result.success("删除成功");
    }
}