package com.campusai.controller;

import com.campusai.common.Result;
import com.campusai.service.OrderInfoService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderInfoController {

    @Resource
    private OrderInfoService orderInfoService;

    @GetMapping("/list")
    public Result list(@RequestParam(required = false) String merchantName) {
        List<?> list;
        if (merchantName != null && !merchantName.trim().isEmpty()) {
            list = orderInfoService.findByMerchantName(merchantName);
        } else {
            list = orderInfoService.findAll();
        }
        return Result.success(list);
    }

    @GetMapping("/count")
    public Result count() {
        return Result.success(orderInfoService.count());
    }
}
