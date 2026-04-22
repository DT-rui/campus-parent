package com.campusai.common;

import com.campusai.annotation.RequirePermission;
import com.campusai.service.SysMenuService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.context.ContextLoader;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Component
public class PermissionInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 如果请求的不是 Controller 方法（比如静态资源），直接放行
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;

        // 2. 检查方法上是否有权限注解
        RequirePermission annotation = handlerMethod.getMethodAnnotation(RequirePermission.class);
        if (annotation == null) {
            return true;
        }

        // 3. 获取需要的权限标识
        String requiredPermission = annotation.value();

        // 4. 获取 Token
        String token = request.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            token = request.getParameter("token");
        }

        if (token == null || token.isEmpty()) {
            sendError(response, "未登录");
            return false;
        }

        // 5. 校验 Token 有效性
        if (JwtUtils.isTokenExpired(token)) {
            sendError(response, "登录已过期，请重新登录");
            return false;
        }

        Long userId = JwtUtils.getUserIdFromToken(token);
        if (userId == null) {
            sendError(response, "无效的令牌");
            return false;
        }

        // 6. 核心：校验权限
        try {
            // 通过 Spring 上下文获取 Service
            SysMenuService sysMenuService = (SysMenuService) ContextLoader.getCurrentWebApplicationContext()
                    .getBean(SysMenuService.class);

            List<String> permissions = sysMenuService.findPermissionsByUserId(userId);

            // 如果没有权限或权限不匹配
            if (permissions == null || !permissions.contains(requiredPermission)) {
                sendError(response, "权限不足，无法执行此操作");
                return false;
            }
        } catch (Exception e) {
            sendError(response, "权限验证异常");
            return false;
        }

        return true;
    }

    /**
     * 统一返回 JSON 格式的错误提示
     */
    private void sendError(HttpServletResponse response, String message) throws Exception {
        response.setStatus(200);
        response.setContentType("application/json;charset=UTF-8");

        Result<String> result = new Result<>();
        result.setCode(403);
        result.setMsg(message);

        response.getWriter().write(new ObjectMapper().writeValueAsString(result));
    }
}
