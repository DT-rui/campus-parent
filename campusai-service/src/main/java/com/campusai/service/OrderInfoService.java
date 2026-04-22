package com.campusai.service;

import com.campusai.entity.OrderInfo;
import java.util.List;

public interface OrderInfoService {
    List<OrderInfo> findAll();
    OrderInfo findById(Long id);
    int count();
    List<OrderInfo> findByMerchantName(String merchantName);
}
