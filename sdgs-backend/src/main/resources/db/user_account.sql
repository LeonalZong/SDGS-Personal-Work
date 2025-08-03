-- 如果存在旧表则删除
DROP TABLE IF EXISTS user_accounts;

-- 创建表
CREATE TABLE user_accounts (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    account VARCHAR(100) NOT NULL COMMENT '普通账号',
    password VARCHAR(100) NOT NULL COMMENT '普通账号密码',
    super_account VARCHAR(100) NOT NULL COMMENT '对应的超级账号',
    super_password VARCHAR(100) NOT NULL COMMENT '超级账号密码',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uq_account (account)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='普通账号及对应超级账号表';

-- 插入初始数据
INSERT INTO user_accounts (account, password, super_account, super_password) VALUES
    ('Expoyoungteam', '794e3133b0430a6534514031f114f461', 'ExpoyoungVicky', '6c7bade1adf383252d0584a9045619d4');

