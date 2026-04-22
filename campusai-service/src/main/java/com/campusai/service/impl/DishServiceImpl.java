package com.campusai.service.impl;

import com.campusai.common.PageResult;
import com.campusai.entity.Dish;
import com.campusai.mapper.DishMapper;
import com.campusai.service.DishService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.File;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class DishServiceImpl implements DishService {
    @Resource
    private DishMapper dishMapper;

    // 🔥 注入 Redis（模块4核心）
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    // 项目一启动，自动往 Redis 写数据！你立刻能看到！
    @PostConstruct
    public void writeRedisOnStart() {
        System.out.println("===== 模块：项目启动，自动写入 Redis =====");
        redisTemplate.opsForValue().set("module4:finished", "YES", 3600, TimeUnit.SECONDS);
    }

    // ====================== 带 Redis 缓存的查询 ======================
    @Override
    public List<Dish> findList() {
        String cacheKey = "dish:all";
        ValueOperations<String, Object> ops = redisTemplate.opsForValue();

        // 1. 先查缓存
        if (redisTemplate.hasKey(cacheKey)) {
            return (List<Dish>) ops.get(cacheKey);
        }

        // 2. 没有缓存，查数据库
        List<Dish> dishList = dishMapper.findAll();

        // 3. 存入缓存，有效期10分钟
        ops.set(cacheKey, dishList, 10, TimeUnit.MINUTES);

        return dishList;
    }

    // ====================== 新增（新增后清除缓存） ======================
    @Override
    public boolean add(Dish dish) {
        boolean result = dishMapper.add(dish) > 0;
        if (result) {
//            redisTemplate.delete(java.util.Arrays.asList("dish:all"));
        }
        return result;
    }

    @Override
    public boolean update(Dish dish) {
        boolean result = dishMapper.update(dish) > 0;
        if (result) {
//            redisTemplate.delete(java.util.Arrays.asList("dish:all"));
        }
        return result;
    }

    @Override
    public boolean delete(Long id) {
        boolean result = dishMapper.delete(id) > 0;
        if (result) {
//            redisTemplate.delete(java.util.Arrays.asList("dish:all"));
        }
        return result;
    }

    // ====================== 根据ID查询 ======================
    @Override
    public Dish getById(Long id) {
        return dishMapper.getById(id);
    }

    // ====================== 分页查询 ======================
    @Override
    public PageResult<Dish> pageQuery(String name, Integer status, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);
        List<Dish> list = dishMapper.pageList(name, status);
        PageInfo<Dish> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }

    // ====================== 图片上传 ======================
    @Override
    public String uploadPic(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }

        try {
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            String fileName = UUID.randomUUID() + suffix;

            // 指向 webapp 下的 upload 目录（开发阶段指向源码目录）
            File uploadDir = new File("F:/campusai-parent/campusai-parent/campusai-web/src/main/webapp/upload");
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            file.transferTo(new File(uploadDir, fileName));
            return fileName;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ====================== 【模块6权限：商家只能看自己菜品】 ======================
    @Override
    public List<Dish> findByMerchantId(Long merchantId) {
        return dishMapper.findByMerchantId(merchantId);
    }

    // ====================== 【模块6权限：商家分页只看自己】 ======================
    @Override
    public PageResult<Dish> pageQueryByMerchantId(Long merchantId, String name, Integer status, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);
        List<Dish> list = dishMapper.pageListByMerchantId(merchantId, name, status);
        PageInfo<Dish> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
    }
}