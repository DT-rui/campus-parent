package com.campusai.service.impl;

import com.campusai.entity.DishStat;
import com.campusai.mapper.DishStatMapper;
import com.campusai.service.DishStatService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class DishStatServiceImpl implements DishStatService {

    @Resource
    private DishStatMapper dishStatMapper;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    private static final String HOT_DISH = "stat:hot:dish";
    private static final String HOT_PACKAGE = "stat:hot:package";

    @Override
    public List<DishStat> getHotDish() {
        List<DishStat> list = (List<DishStat>) redisTemplate.opsForValue().get(HOT_DISH);
        if (list != null) {
            return list;
        }

        list = dishStatMapper.findHotDish();
        redisTemplate.opsForValue().set(HOT_DISH, list, 1, TimeUnit.HOURS);
        return list;
    }

    @Override
    public List<DishStat> getHotPackage() {
        List<DishStat> list = (List<DishStat>) redisTemplate.opsForValue().get(HOT_PACKAGE);
        if (list != null) {
            return list;
        }

        list = dishStatMapper.findHotPackage();
        redisTemplate.opsForValue().set(HOT_PACKAGE, list, 1, TimeUnit.HOURS);
        return list;
    }

    // 定时刷新缓存（每天凌晨1点）
    @Scheduled(cron = "0 0 1 * * ?")
    public void refreshCache() {
        System.out.println("定时刷新热门数据缓存");
        redisTemplate.delete(HOT_DISH);
        redisTemplate.delete(HOT_PACKAGE);
        getHotDish();
        getHotPackage();
    }
}