package com.campusai.entity;

import java.math.BigDecimal;
import java.util.List;

public class Package {
    private Long id;
    private Long merchantId;
    private String name;
    private String image;
    private BigDecimal price;
    private Integer status;

    // 多对多：一个套餐包含多个菜品
    private List<Dish> dishList;

    // getter & setter 全量
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public List<Dish> getDishList() {
        return dishList;
    }

    public void setDishList(List<Dish> dishList) {
        this.dishList = dishList;
    }
}