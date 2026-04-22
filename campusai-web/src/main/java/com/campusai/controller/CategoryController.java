package com.campusai.controller;
import com.campusai.common.Result;
import com.campusai.service.DishCategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
@RestController
@RequestMapping("/category")
public class CategoryController {
    @Resource private DishCategoryService service;
    @GetMapping("/list")
    public Result list(){return Result.success(service.list());}
}