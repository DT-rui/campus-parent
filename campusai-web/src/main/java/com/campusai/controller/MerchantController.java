package com.campusai.controller;

import com.campusai.annotation.RequirePermission;
import com.campusai.common.JwtUtils;
import com.campusai.common.Result;
import com.campusai.entity.Merchant;
import com.campusai.service.MerchantService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/merchant")
public class MerchantController {

    @Resource
    private MerchantService merchantService;

    // 查询所有商家
    @GetMapping("/list")
    public Result<List<Merchant>> list() {
        return Result.success(merchantService.list());
    }

    // 新增商家
    @PostMapping("/add")
    @RequirePermission("merchant:add")
    public Result add(@RequestBody Merchant merchant) {
        // 新增默认状态：0（待审核）
        merchant.setStatus(0);
        return merchantService.add(merchant) ? Result.success() : Result.error("新增失败");
    }

    // 修改商家
    @PostMapping("/update")
    @RequirePermission("merchant:update")
    public Result update(@RequestBody Merchant merchant, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer type = JwtUtils.getTypeFromToken(token);

        // 普通商家不允许修改
        if (type != null && type == 2) {
            return Result.error("无权限修改商家信息");
        }

        return merchantService.update(merchant) ? Result.success() : Result.error("修改失败");
    }

    // 商家审核（只有管理员能审核）
    @GetMapping("/audit")
    public Result audit(Long id, Integer status, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token == null) {
            return Result.error("请先登录");
        }

        Integer type = JwtUtils.getTypeFromToken(token);

        // 只有超级管理员（type=1）可以审核
        if (type == null || type != 1) {
            return Result.error("只有管理员可进行审核");
        }

        return merchantService.audit(id, status) ? Result.success() : Result.error("审核失败");
    }

    // ================== 模块六权限：分页查询（必加） ==================
    @GetMapping("/page")
    public Result page(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status
    ) {
        return Result.success(merchantService.pageQuery(name, status, page, pageSize));
    }

    // ================== 模块六权限：根据ID查询（必加） ==================
    @GetMapping("/getById")
    public Result getById(Long id) {
        return Result.success(merchantService.getById(id));
    }
}