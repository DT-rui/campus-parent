package com.campusai.service.impl;
import com.campusai.entity.DishCategory;
import com.campusai.mapper.DishCategoryMapper;
import com.campusai.service.DishCategoryService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
@Service
public class DishCategoryServiceImpl implements DishCategoryService {
    @Resource private DishCategoryMapper mapper;
    public List<DishCategory> list(){return mapper.list();}
}