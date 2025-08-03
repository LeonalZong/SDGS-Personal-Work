package com.sdgs.mapper;

import com.sdgs.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    
    /**
     * 根据普通账号查询用户信息
     */
    @Select("SELECT id, account, password, super_account, super_password, created_at, updated_at " +
            "FROM user_accounts WHERE account = #{account}")
    @Results(id = "userResultMap", value = {
        @Result(property = "id", column = "id"),
        @Result(property = "account", column = "account"),
        @Result(property = "password", column = "password"),
        @Result(property = "superAccount", column = "super_account"),
        @Result(property = "superPassword", column = "super_password"),
        @Result(property = "createdAt", column = "created_at"),
        @Result(property = "updatedAt", column = "updated_at")
    })
    User findByAccount(@Param("account") String account);
    
    /**
     * 根据超级账号查询用户信息
     */
    @Select("SELECT id, account, password, super_account, super_password, created_at, updated_at " +
            "FROM user_accounts WHERE super_account = #{superAccount}")
    @ResultMap("userResultMap")
    User findBySuperAccount(@Param("superAccount") String superAccount);
    
    /**
     * 更新普通账号密码（使用加密后的超级账号密码验证）
     */
    @Update("UPDATE user_accounts SET password = #{newPassword}, updated_at = CURRENT_TIMESTAMP " +
            "WHERE account = #{account} AND super_account = #{superAccount}")
    int updateNormalPasswordWithEncryptedSuper(@Param("account") String account, 
                                             @Param("superAccount") String superAccount, 
                                             @Param("newPassword") String newPassword);
    
    /**
     * 获取所有用户账号信息（仅用于超级账号管理）
     */
    @Select("SELECT id, account, super_account, created_at, updated_at " +
            "FROM user_accounts ORDER BY created_at DESC")
    @Results(id = "userListResultMap", value = {
        @Result(property = "id", column = "id"),
        @Result(property = "account", column = "account"),
        @Result(property = "superAccount", column = "super_account"),
        @Result(property = "createdAt", column = "created_at"),
        @Result(property = "updatedAt", column = "updated_at")
    })
    List<User> getAllUsers();
} 