package com.sdgs.controller;

import com.sdgs.common.JwtUtils;
import com.sdgs.common.Result;
import com.sdgs.entity.User;
import com.sdgs.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/user") // 恢复为/api/user
@CrossOrigin
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    /**
     * 测试接口 - 验证控制器是否正常工作
     */
    @GetMapping("/test")
    public Result<String> test() {
        return Result.success("UserController is working!");
    }
    
    /**
     * 普通账号登录
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> normalLogin(@RequestBody LoginRequest request) {
        try {
            if (request.getAccount() == null || request.getPassword() == null) {
                return Result.error(400, "账号和密码不能为空");
            }
            
            boolean isValid = userService.validateNormalLogin(request.getAccount(), request.getPassword());
            if (isValid) {
                log.info("普通账号登录成功, account: {}", request.getAccount());
                
                // 生成JWT Token
                String token = jwtUtils.generateToken(request.getAccount(), "ROLE_USER");
                
                Map<String, Object> result = new HashMap<>();
                result.put("token", token);
                result.put("account", request.getAccount());
                result.put("role", "ROLE_USER");
                
                return Result.success(result);
            } else {
                log.warn("普通账号登录失败, account: {}", request.getAccount());
                return Result.error(401, "账号或密码错误");
            }
        } catch (Exception e) {
            log.error("普通账号登录异常, account: {}", request.getAccount(), e);
            return Result.error(500, "登录失败");
        }
    }
    
    /**
     * 超级账号验证（用于管理普通账号）
     */
    @PostMapping("/super/validate")
    public Result<Map<String, Object>> superValidate(@RequestBody SuperLoginRequest request) {
        try {
            if (request.getSuperAccount() == null || request.getSuperPassword() == null) {
                return Result.error(400, "超级账号和密码不能为空");
            }
            
            boolean isValid = userService.validateSuperLogin(request.getSuperAccount(), request.getSuperPassword());
            if (isValid) {
                log.info("超级账号验证成功, superAccount: {}", request.getSuperAccount());
                
                // 生成JWT Token
                String token = jwtUtils.generateToken(request.getSuperAccount(), "ROLE_ADMIN");
                
                Map<String, Object> result = new HashMap<>();
                result.put("token", token);
                result.put("account", request.getSuperAccount());
                result.put("role", "ROLE_ADMIN");
                
                return Result.success(result);
            } else {
                log.warn("超级账号验证失败, superAccount: {}", request.getSuperAccount());
                return Result.error(401, "超级账号或密码错误");
            }
        } catch (Exception e) {
            log.error("超级账号验证异常, superAccount: {}", request.getSuperAccount(), e);
            return Result.error(500, "验证失败");
        }
    }
    
    /**
     * 更新普通账号密码（需要超级账号权限）
     */
    @PutMapping("/password/normal")
    public Result<String> updateNormalPassword(@RequestBody UpdateNormalPasswordRequest request) {
        try {
            if (request.getAccount() == null || request.getSuperAccount() == null || 
                request.getSuperPassword() == null || request.getNewPassword() == null) {
                return Result.error(400, "所有参数都不能为空");
            }
            
            boolean success = userService.updateNormalPassword(
                request.getAccount(), 
                request.getSuperAccount(), 
                request.getSuperPassword(), 
                request.getNewPassword()
            );
            
            if (success) {
                return Result.success("密码更新成功");
            } else {
                return Result.error(400, "密码更新失败，请检查权限或账号信息");
            }
        } catch (Exception e) {
            log.error("更新普通账号密码异常, account: {}", request.getAccount(), e);
            return Result.error(500, "密码更新失败");
        }
    }
    
    /**
     * 重置密码为默认值（需要超级账号权限）
     */
    @PostMapping("/password/reset")
    public Result<String> resetPassword(@RequestBody ResetPasswordRequest request) {
        try {
            if (request.getAccount() == null || request.getSuperAccount() == null || 
                request.getSuperPassword() == null) {
                return Result.error(400, "所有参数都不能为空");
            }
            
            boolean success = userService.resetPassword(
                request.getAccount(), 
                request.getSuperAccount(), 
                request.getSuperPassword()
            );
            
            if (success) {
                return Result.success("密码重置成功，默认密码为：Teamer1029");
            } else {
                return Result.error(400, "密码重置失败，请检查权限或账号信息");
            }
        } catch (Exception e) {
            log.error("重置密码异常, account: {}", request.getAccount(), e);
            return Result.error(500, "密码重置失败");
        }
    }
    
    /**
     * 获取所有用户账号信息（需要超级账号权限）
     */
    @GetMapping("/list")
    public Result<List<User>> getAllUsers() {
        try {
            // 从JWT Token中获取用户信息
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return Result.error(401, "未认证");
            }
            
            // 检查是否为超级管理员
            String role = authentication.getAuthorities().stream()
                    .findFirst()
                    .map(Object::toString)
                    .orElse("");
            
            if (!"ROLE_ADMIN".equals(role)) {
                return Result.error(403, "需要超级管理员权限");
            }
            
            List<User> users = userService.getAllUsers();
            return Result.success(users);
        } catch (Exception e) {
            log.error("获取用户列表异常", e);
            return Result.error(500, "获取用户列表失败");
        }
    }
    
    // 请求体类保持不变
    public static class LoginRequest {
        private String account;
        private String password;
        
        // getters and setters
        public String getAccount() { return account; }
        public void setAccount(String account) { this.account = account; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
    
    public static class SuperLoginRequest {
        private String superAccount;
        private String superPassword;
        
        // getters and setters
        public String getSuperAccount() { return superAccount; }
        public void setSuperAccount(String superAccount) { this.superAccount = superAccount; }
        public String getSuperPassword() { return superPassword; }
        public void setSuperPassword(String superPassword) { this.superPassword = superPassword; }
    }
    
    public static class UpdateNormalPasswordRequest {
        private String account;
        private String superAccount;
        private String superPassword;
        private String newPassword;
        
        // getters and setters
        public String getAccount() { return account; }
        public void setAccount(String account) { this.account = account; }
        public String getSuperAccount() { return superAccount; }
        public void setSuperAccount(String superAccount) { this.superAccount = superAccount; }
        public String getSuperPassword() { return superPassword; }
        public void setSuperPassword(String superPassword) { this.superPassword = superPassword; }
        public String getNewPassword() { return newPassword; }
        public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
    }
    
    public static class ResetPasswordRequest {
        private String account;
        private String superAccount;
        private String superPassword;
        
        // getters and setters
        public String getAccount() { return account; }
        public void setAccount(String account) { this.account = account; }
        public String getSuperAccount() { return superAccount; }
        public void setSuperAccount(String superAccount) { this.superAccount = superAccount; }
        public String getSuperPassword() { return superPassword; }
        public void setSuperPassword(String superPassword) { this.superPassword = superPassword; }
    }
} 