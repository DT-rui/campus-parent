package com.campusai.common;

/**
 * @author CampusAI
 * @description Redis Key 常量类
 */
public class RedisKeyConstant {
    /**
     * 短信验证码防刷Key前缀
     */
    public static final String SMS_CODE_LIMIT = "sms:code:limit:";

    /**
     * 短信验证码存储Key前缀
     */
    public static final String SMS_CODE = "sms:code:";
}