package com.sdgs.entity;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class User {
    private Long id;
    private String account;           // 普通账号
    private String password;          // 普通账号密码
    private String superAccount;      // 对应的超级账号
    private String superPassword;     // 超级账号密码
    private LocalDateTime createdAt;  // 创建时间
    private LocalDateTime updatedAt;  // 更新时间
} 