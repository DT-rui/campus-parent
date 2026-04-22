package com.campusai.service.impl;

import com.campusai.common.PageResult;
import com.campusai.entity.Merchant;
import com.campusai.mapper.MerchantMapper;
import com.campusai.service.MerchantService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class MerchantServiceImpl implements MerchantService {

    @Resource
    private MerchantMapper merchantMapper;

    @Override
    public List<Merchant> list() {
        return merchantMapper.list();
    }

    @Override
    public boolean add(Merchant merchant) {
        return merchantMapper.add(merchant) > 0;
    }

    @Override
    public boolean update(Merchant merchant) {
        return merchantMapper.update(merchant) > 0;
    }

    @Override
    public boolean audit(Long id, Integer status) {
        return merchantMapper.audit(id, status) > 0;
    }

    // ================== 模块六权限需要：分页查询 ==================
    @Override
    public PageResult<Merchant> pageQuery(String name, Integer status, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);
        List<Merchant> list = merchantMapper.pageList(name, status);
        PageInfo<Merchant> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }

    // ================== 模块六权限需要：根据ID查询 ==================
    @Override
    public Merchant getById(Long id) {
        return merchantMapper.getById(id);
    }
}