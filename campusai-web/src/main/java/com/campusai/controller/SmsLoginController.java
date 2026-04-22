package com.campusai.controller;

import com.campusai.common.JwtUtils;
import com.campusai.common.Result;
import com.campusai.entity.SysUser;
import com.campusai.service.SmsService;
import com.campusai.service.SysMenuService;
import com.campusai.service.SysUserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/auth")
public class SmsLoginController {

    @Resource
    private SmsService smsService;

    @Resource
    private SysUserService sysUserService;

    @Resource
    private SysMenuService sysMenuService;

    @PostMapping("/sendCode")
    @ResponseBody
    public Result sendCode(@RequestParam("phone") String phone) {
        try {
            if (phone == null || !phone.matches("^1[3-9]\\d{9}$")) {
                return Result.error("手机号格式不正确");
            }

            smsService.sendSmsCode(phone);
            return Result.success("验证码已发送，请在控制台查看");
            
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("发送失败：" + e.getMessage());
        }
    }

    @PostMapping("/smsLogin")
    @ResponseBody
    public Result smsLogin(@RequestBody Map<String, String> params, HttpServletResponse response) {
        try {
            String phone = params.get("phone");
            String code = params.get("code");

            if (phone == null || code == null) {
                return Result.error("参数不完整");
            }

            boolean verified = smsService.verifySmsCode(phone, code);
            if (!verified) {
                return Result.error("验证码错误或已过期");
            }

            SysUser user = sysUserService.findByUsername(phone);
            if (user == null) {
                user = new SysUser();
                user.setUsername(phone);
                user.setPassword("123456");
                user.setNickname("用户" + phone.substring(7));
                user.setType(1);
                user.setStatus(1);
                sysUserService.add(user);
                user = sysUserService.findByUsername(phone);
            }

            if (user.getStatus() != null && user.getStatus() == 0) {
                return Result.error("账号已被禁用");
            }

            String token = JwtUtils.generateToken(
                    user.getId(),
                    user.getUsername(),
                    user.getNickname(),
                    user.getMerchantId(),
                    user.getType()
            );

            List<String> permissions = sysMenuService.findPermissionsByUserId(user.getId());

            Map<String, Object> loginInfo = new HashMap<>();
            loginInfo.put("token", token);
            loginInfo.put("userId", user.getId());
            loginInfo.put("username", user.getUsername());
            loginInfo.put("nickname", user.getNickname());
            loginInfo.put("type", user.getType());
            loginInfo.put("merchantId", user.getMerchantId());
            loginInfo.put("permissions", permissions);

            response.setHeader("Authorization", token);

            return Result.success(loginInfo);

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("登录失败：" + e.getMessage());
        }
    }
}
