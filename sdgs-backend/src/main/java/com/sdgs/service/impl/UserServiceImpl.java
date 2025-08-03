package com.sdgs.service.impl;

import com.sdgs.common.PasswordUtils;
import com.sdgs.entity.User;
import com.sdgs.mapper.UserMapper;
import com.sdgs.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    // 移除未使用的依赖
    // @Autowired
    // private PasswordMigrationUtils passwordMigrationUtils;
    
    @Override
    public boolean validateNormalLogin(String account, String password) {
        try {
            // 获取用户信息
            User user = userMapper.findByAccount(account);
            if (user == null) {
                log.warn("账号不存在, account: {}", account);
                return false;
            }
            
            // 验证密码
            boolean isValid = PasswordUtils.verify(password, user.getPassword());
            if (isValid) {
                log.info("普通账号登录验证成功, account: {}", account);
            } else {
                log.warn("普通账号密码验证失败, account: {}", account);
            }
            
            return isValid;
        } catch (Exception e) {
            log.error("验证普通账号登录失败, account: {}", account, e);
            return false;
        }
    }
    
    @Override
    public boolean validateSuperLogin(String superAccount, String superPassword) {
        try {
            // 获取用户信息
            User user = userMapper.findBySuperAccount(superAccount);
            if (user == null) {
                log.warn("超级账号不存在, superAccount: {}", superAccount);
                return false;
            }
            
            // 验证密码
            boolean isValid = PasswordUtils.verify(superPassword, user.getSuperPassword());
            if (isValid) {
                log.info("超级账号登录验证成功, superAccount: {}", superAccount);
            } else {
                log.warn("超级账号密码验证失败, superAccount: {}", superAccount);
            }
            
            return isValid;
        } catch (Exception e) {
            log.error("验证超级账号登录失败, superAccount: {}", superAccount, e);
            return false;
        }
    }
    
    @Override
    public boolean updateNormalPassword(String account, String superAccount, String superPassword, String newPassword) {
        try {
            // 首先验证超级账号权限
            if (!validateSuperLogin(superAccount, superPassword)) {
                log.warn("超级账号验证失败，无法更新普通账号密码, account: {}, superAccount: {}", account, superAccount);
                return false;
            }
            
            // 加密新密码
            String encryptedNewPassword = PasswordUtils.encrypt(newPassword);
            
            // 修改SQL查询，使用加密后的超级账号密码进行验证
            int result = userMapper.updateNormalPasswordWithEncryptedSuper(account, superAccount, encryptedNewPassword);
            if (result > 0) {
                log.info("成功更新普通账号密码, account: {}", account);
                return true;
            } else {
                log.warn("更新普通账号密码失败，可能是账号不存在或权限不足, account: {}", account);
                return false;
            }
        } catch (Exception e) {
            log.error("更新普通账号密码失败, account: {}", account, e);
            return false;
        }
    }
    
    @Override
    public List<User> getAllUsers() {
        try {
            return userMapper.getAllUsers();
        } catch (Exception e) {
            log.error("获取所有用户信息失败", e);
            return null;
        }
    }
    
    @Override
    public boolean resetPassword(String account, String superAccount, String superPassword) {
        try {
            // 首先验证超级账号权限
            if (!validateSuperLogin(superAccount, superPassword)) {
                log.warn("超级账号验证失败，无法重置密码, account: {}, superAccount: {}", account, superAccount);
                return false;
            }
            
            // 重置为默认密码
            String defaultPassword = "Teamer1029";
            String encryptedDefaultPassword = PasswordUtils.encrypt(defaultPassword);
            
            int result = userMapper.updateNormalPasswordWithEncryptedSuper(account, superAccount, encryptedDefaultPassword);
            if (result > 0) {
                log.info("成功重置普通账号密码为默认值, account: {}", account);
                return true;
            } else {
                log.warn("重置普通账号密码失败，可能是账号不存在或权限不足, account: {}", account);
                return false;
            }
        } catch (Exception e) {
            log.error("重置普通账号密码失败, account: {}", account, e);
            return false;
        }
    }
} 