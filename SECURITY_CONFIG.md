# Spring Security 配置说明

## 配置概述

我们已经为项目配置了 Spring Security，实现以下安全策略：

### 访问规则

- ✅ **允许所有 GET 请求** - 用户端前端可以正常获取数据
- ✅ **允许所有 OPTIONS 请求** - 支持 CORS 预检请求
- ❌ **拒绝其他所有 HTTP 方法** - POST、PUT、DELETE、PATCH 等都被禁止

### 配置文件说明

#### 1. SecurityConfig.java

主要的安全配置类，包含：

- HTTP 方法访问控制
- CORS 配置
- 会话管理（无状态）
- 安全头配置
- 自定义异常处理

#### 2. CustomAccessDeniedHandler.java

自定义访问拒绝处理器，当用户尝试使用非 GET 方法时返回友好的错误信息。

#### 3. WebMvcConfig.java

更新了 CORS 配置，只允许 GET 和 OPTIONS 方法。

## 测试验证

### 测试用例

1. **GET 请求应该成功**

   ```bash
   curl -X GET http://localhost:8080/api/test/ping
   ```

   预期：返回正常响应

2. **POST 请求应该被拒绝**

   ```bash
   curl -X POST http://localhost:8080/api/test/ping
   ```

   预期：返回 405 错误和自定义错误信息

3. **PUT 请求应该被拒绝**

   ```bash
   curl -X PUT http://localhost:8080/api/test/ping
   ```

   预期：返回 405 错误和自定义错误信息

4. **DELETE 请求应该被拒绝**
   ```bash
   curl -X DELETE http://localhost:8080/api/test/ping
   ```
   预期：返回 405 错误和自定义错误信息

### 错误响应格式

当使用非 GET 方法时，会收到如下格式的错误响应：

```json
{
  "code": 405,
  "message": "该接口仅支持GET请求，不允许使用 POST 方法",
  "path": "/api/test/ping",
  "timestamp": 1693123456789
}
```

## 前端配置建议

### sdgs-user 前端项目

确保所有 API 调用都使用 GET 方法：

```javascript
// 正确的做法
const response = await fetch("/api/data", {
  method: "GET",
});

// 错误的做法 - 会被拒绝
const response = await fetch("/api/data", {
  method: "POST",
  body: JSON.stringify(data),
});
```

## 生产环境建议

1. **CORS 配置**：在生产环境中，将 `allowedOriginPatterns("*")` 替换为具体的前端域名
2. **HTTPS**：启用 HTTPS 并配置相应的安全头
3. **日志监控**：添加访问日志来监控被拒绝的请求

## 注意事项

- 这个配置确保了只有读取操作被允许，完全符合"用户端只能查看数据"的安全要求
- 如果将来需要允许特定的 POST 请求（如登录），可以在 SecurityConfig 中添加特定的规则
- OPTIONS 请求被允许是为了支持浏览器的 CORS 预检机制
