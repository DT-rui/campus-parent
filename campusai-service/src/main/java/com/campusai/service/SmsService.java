package com.campusai.service;

public interface SmsService {
    void sendSmsCode(String phone);
    boolean verifySmsCode(String phone, String code);
}
