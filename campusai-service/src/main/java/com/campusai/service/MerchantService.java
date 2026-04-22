package com.campusai.service;

import com.campusai.common.PageResult;
import com.campusai.entity.Merchant;
import java.util.List;

public interface MerchantService {
    List<Merchant> list();
    boolean add(Merchant merchant);
    boolean update(Merchant merchant);
    boolean audit(Long id, Integer status);

    // 模块六权限所需
    PageResult<Merchant> pageQuery(String name, Integer status, Integer page, Integer pageSize);
    Merchant getById(Long id);
}