package com.campusai.controller;

import com.campusai.common.Result;
import com.campusai.service.DishStatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/stat")
public class DishStatController {

    @Resource
    private DishStatService dishStatService;

    @GetMapping("/hot/dish")
    public Result hotDish() {
        return Result.success(dishStatService.getHotDish());
    }

    @GetMapping("/hot/package")
    public Result hotPackage() {
        return Result.success(dishStatService.getHotPackage());
    }
}