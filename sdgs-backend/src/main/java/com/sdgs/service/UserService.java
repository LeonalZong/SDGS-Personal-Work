package com.sdgs.service;

import com.sdgs.entity.User;
import java.util.List;

public interface UserService {
    
    /**
     * 普通账号登录验证
     */
    boolean validateNormalLogin(String account, String password);
    
    /**
     * 超级账号登录验证
     */
    boolean validateSuperLogin(String superAccount, String superPassword);
    
    /**
     * 更新普通账号密码（需要超级账号验证）
     */
    boolean updateNormalPassword(String account, String superAccount, String superPassword, String newPassword);
    
    /**
     * 获取所有用户账号信息（仅用于超级账号管理）
     */
    List<User> getAllUsers();
    
    /**
     * 重置密码为默认值
     */
    boolean resetPassword(String account, String superAccount, String superPassword);
} 