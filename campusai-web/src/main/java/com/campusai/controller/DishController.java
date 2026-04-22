package com.campusai.controller;

import com.campusai.annotation.RequirePermission;
import com.campusai.common.JwtUtils;
import com.campusai.common.Result;
import com.campusai.entity.Dish;
import com.campusai.service.DishService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;

@RestController
@RequestMapping("/dish")
public class DishController {

    @Resource
    private DishService dishService;

    // ========== 1. 查询全部（商家只能查自己） ==========
    @GetMapping("/list")
    public Result list(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer type = JwtUtils.getTypeFromToken(token);
        Long merchantId = JwtUtils.getMerchantIdFromToken(token);

        // 商家只能看自己的菜品
        if (type != null && type == 2) {
            return Result.success(dishService.findByMerchantId(merchantId));
        }

        // 管理员看全部
        return Result.success(dishService.findList());
    }

    // ========== 2. 根据ID查询 ==========
    @GetMapping("/getById")
    public Result getById(Long id, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer type = JwtUtils.getTypeFromToken(token);
        Long merchantId = JwtUtils.getMerchantIdFromToken(token);

        Dish dish = dishService.getById(id);
        if (dish == null) {
            return Result.error("菜品不存在");
        }

        // 商家只能看自己的
        if (type != null && type == 2 && !dish.getMerchantId().equals(merchantId)) {
            return Result.error("无权查看他人菜品");
        }

        return Result.success(dish);
    }

    // ========== 3. 新增（自动绑定商家ID） ==========
    @PostMapping("/add")
    @RequirePermission("dish:add")
    public Result add(@RequestBody Dish dish, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer type = JwtUtils.getTypeFromToken(token);
        Long merchantId = JwtUtils.getMerchantIdFromToken(token);

        // 商家新增自动绑定自己的 merchantId
        if (type != null && type == 2) {
            dish.setMerchantId(merchantId);
        }

        return dishService.add(dish) ? Result.success() : Result.error("添加失败");
    }

    // ========== 4. 修改（商家只能改自己） ==========
    @PostMapping("/update")
    @RequirePermission("dish:update")
    public Result update(@RequestBody Dish dish, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer type = JwtUtils.getTypeFromToken(token);
        Long merchantId = JwtUtils.getMerchantIdFromToken(token);

        // 商家只能修改自己的菜品
        if (type != null && type == 2) {
            Dish oldDish = dishService.getById(dish.getId());
            if (oldDish == null || !oldDish.getMerchantId().equals(merchantId)) {
                return Result.error("无权修改他人菜品");
            }
            dish.setMerchantId(merchantId);
        }

        return dishService.update(dish) ? Result.success() : Result.error("修改失败");
    }

    // ========== 5. 删除（商家只能删自己） ==========
    @GetMapping("/delete")
    @RequirePermission("dish:delete")
    public Result delete(Long id, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer type = JwtUtils.getTypeFromToken(token);
        Long merchantId = JwtUtils.getMerchantIdFromToken(token);

        // 商家只能删除自己的菜品
        if (type != null && type == 2) {
            Dish oldDish = dishService.getById(id);
            if (oldDish == null || !oldDish.getMerchantId().equals(merchantId)) {
                return Result.error("无权删除他人菜品");
            }
        }

        return dishService.delete(id) ? Result.success() : Result.error("删除失败");
    }

    // ========== 6. 分页（商家只能查自己） ==========
    @GetMapping("/page")
    public Result page(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status,
            HttpServletRequest request
    ) {
        String token = request.getHeader("Authorization");
        Integer type = JwtUtils.getTypeFromToken(token);
        Long merchantId = JwtUtils.getMerchantIdFromToken(token);

        // 商家分页只查自己
        if (type != null && type == 2) {
            return Result.success(dishService.pageQueryByMerchantId(merchantId, name, status, page, pageSize));
        }

        return Result.success(dishService.pageQuery(name, status, page, pageSize));
    }

    @PostMapping("/save")
    public Result save(
            @RequestParam(value = "id", required = false) String idStr,
            @RequestParam String name,
            @RequestParam String price,
            @RequestParam String status,
            @RequestParam(value = "image", required = false) String image,
            HttpServletRequest request
    ) {
        try {
            String token = request.getHeader("Authorization");
            Integer type = JwtUtils.getTypeFromToken(token);
            Long merchantId = JwtUtils.getMerchantIdFromToken(token);

            Long id = null;
            if (idStr != null && !idStr.trim().isEmpty()) {
                id = Long.parseLong(idStr.trim());
            }

            BigDecimal priceVal = new BigDecimal(price.trim());
            Integer statusVal = Integer.parseInt(status.trim());

            Dish dish = new Dish();
            dish.setId(id);
            dish.setName(name);
            dish.setPrice(priceVal);
            dish.setStatus(statusVal);

            // 处理图片路径
            if (image != null && !image.trim().isEmpty()) {
                // 提取文件名（去掉 /images/ 前缀）
                String imageName = image.replace("/images/", "");
                dish.setImage(imageName);
            }

            // 权限控制：商家只能用自己的商户ID
            if (type != null && type == 2) {
                dish.setMerchantId(merchantId);
            } else {
                dish.setMerchantId(1L);
            }

            dish.setCategoryId(1L);

            // 如果是修改且没有新图片，保留旧图片
            if (id != null && dish.getImage() == null) {
                Dish oldDish = dishService.getById(id);
                if (oldDish != null) {
                    dish.setImage(oldDish.getImage());
                }
            }

            if (id != null) {
                dishService.update(dish);
            } else {
                dishService.add(dish);
            }

            return Result.success("保存成功");

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("保存失败");
        }
    }
}