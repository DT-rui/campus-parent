package com.campusai.service;

import com.campusai.common.PageResult;
import com.campusai.entity.Dish;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface DishService {
    List<Dish> findList();
    boolean add(Dish dish);
    boolean update(Dish dish);
    boolean delete(Long id);
    Dish getById(Long id);
    PageResult<Dish> pageQuery(String name, Integer status, Integer page, Integer pageSize);

    // 图片上传
    String uploadPic(MultipartFile file);

    // ===================== 模块六权限：商家只能查看自己菜品 =====================
    List<Dish> findByMerchantId(Long merchantId);
    PageResult<Dish> pageQueryByMerchantId(Long merchantId, String name, Integer status, Integer page, Integer pageSize);
}