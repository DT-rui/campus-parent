package com.campusai.service.impl;

import com.campusai.entity.OrderInfo;
import com.campusai.mapper.OrderInfoMapper;
import com.campusai.service.OrderInfoService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class OrderInfoServiceImpl implements OrderInfoService {

    @Resource
    private OrderInfoMapper orderInfoMapper;

    @Override
    public List<OrderInfo> findAll() {
        return orderInfoMapper.findAll();
    }

    @Override
    public OrderInfo findById(Long id) {
        return orderInfoMapper.findById(id);
    }

    @Override
    public int count() {
        return orderInfoMapper.count();
    }

    @Override
    public List<OrderInfo> findByMerchantName(String merchantName) {
        return orderInfoMapper.findByMerchantName(merchantName);
    }
}
