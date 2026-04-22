package com.campusai.controller;

import com.campusai.common.JwtUtils;
import com.campusai.common.Result;
import com.campusai.entity.SysUser;
import com.campusai.service.SysUserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Resource
    private SysUserService sysUserService;

    // ===================== 【终极纯净版登录：无权限、无加密、绝对能跑】 =====================
    @PostMapping("/login")
    @ResponseBody
    public Result login(@RequestBody Map<String, Object> params, HttpServletResponse response) {
        try {
            String username = (String) params.get("username");
            String password = (String) params.get("password");

            // 1. 查询用户
            SysUser user = sysUserService.findByUsername(username);
            if (user == null) {
                return Result.error("用户不存在");
            }

            // 2. 明文对比密码（123456）
            if (!user.getPassword().equals(password)) {
                return Result.error("密码错误");
            }

            // 3. 生成 token
            String token = JwtUtils.generateToken(
                    user.getId(),
                    user.getUsername(),
                    user.getNickname(),
                    user.getMerchantId(),
                    user.getType()
            );

            // 4. 返回最简单的登录信息（不查任何权限）
            Map<String, Object> loginInfo = new HashMap<>();
            loginInfo.put("token", token);
            loginInfo.put("userId", user.getId());
            loginInfo.put("username", user.getUsername());
            loginInfo.put("nickname", user.getNickname());
            loginInfo.put("type", user.getType());
            loginInfo.put("merchantId", user.getMerchantId());
            loginInfo.put("permissions", new Object[]{}); // 空权限

            response.setHeader("Authorization", token);
            return Result.success(loginInfo);

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("登录失败：系统异常");
        }
    }

    // ===================== 以下全部简化 =====================
    @GetMapping("/info")
    @ResponseBody
    public Result getUserInfo() {
        return Result.success(new HashMap<>());
    }

    @PostMapping("/logout")
    @ResponseBody
    public Result logout() {
        return Result.success("退出成功");
    }

    @PostMapping("/updatePassword")
    @ResponseBody
    public Result updatePassword() {
        return Result.error("未开放");
    }
}