package com.campusai.service.impl;

import com.campusai.service.SmsService;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class SmsServiceImpl implements SmsService {

    @Resource
    private RedisTemplate<String, String> redisTemplate;

    private static final String SMS_CODE_PREFIX = "sms:code:";
    private static final String SMS_TIME_PREFIX = "sms:time:";
    private static final long CODE_EXPIRE_MINUTES = 5;
    private static final long SEND_INTERVAL_SECONDS = 60;

    @Override
    public void sendSmsCode(String phone) {
        String timeKey = SMS_TIME_PREFIX + phone;
        ValueOperations<String, String> ops = redisTemplate.opsForValue();

        // 1. 检查是否频繁发送
        String lastTimeStr = ops.get(timeKey);
        if (lastTimeStr != null) {
            long lastTime = Long.parseLong(lastTimeStr);
            long passed = (System.currentTimeMillis() - lastTime) / 1000;
            if (passed < SEND_INTERVAL_SECONDS) {
                throw new RuntimeException("请勿频繁发送，请 " + (SEND_INTERVAL_SECONDS - passed) + " 秒后重试");
            }
        }

        String code = generateCode();
        String codeKey = SMS_CODE_PREFIX + phone;

        // 2. 保存验证码 (5分钟) -> 使用 set + expire 分开写，避开 setEx 的版本差异
        ops.set(codeKey, code);
        redisTemplate.expire(codeKey, CODE_EXPIRE_MINUTES, TimeUnit.MINUTES);

        // 3. 保存发送时间 (60秒)
        ops.set(timeKey, String.valueOf(System.currentTimeMillis()));
        redisTemplate.expire(timeKey, SEND_INTERVAL_SECONDS, TimeUnit.SECONDS);

        System.out.println("【模拟发送短信】手机号：" + phone + "，验证码：" + code);
    }

    @Override
    public boolean verifySmsCode(String phone, String code) {
        String codeKey = SMS_CODE_PREFIX + phone;
        String storedCode = redisTemplate.opsForValue().get(codeKey);

        if (storedCode != null && storedCode.equals(code)) {
            redisTemplate.execute((RedisCallback<Object>) connection -> {
                connection.del(codeKey.getBytes());
                connection.del((SMS_TIME_PREFIX + phone).getBytes());
                return null;
            });
            return true;
        }
        return false;
    }

    private String generateCode() {
        return String.valueOf(new Random().nextInt(900000) + 100000);
    }
}
