package com.sdgs.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomAccessDeniedHandler customAccessDeniedHandler;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 禁用CSRF，因为我们主要是API服务
                .csrf(csrf -> csrf.disable())
                
                // 配置会话管理为无状态
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                
                // 配置授权规则
                .authorizeHttpRequests(authz -> authz
                        // 优先允许admin路径的所有HTTP方法
                        .requestMatchers("/admin/**").permitAll()
                        
                        // 允许所有GET请求
                        .requestMatchers(HttpMethod.GET, "/**").permitAll()
                        
                        // 允许OPTIONS请求（用于CORS预检）
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        
                        // 拒绝所有其他HTTP方法（POST, PUT, DELETE, PATCH等）
                        .anyRequest().denyAll())
                
                // 配置CORS
                .cors(cors -> cors.configurationSource(request -> {
                    var corsConfiguration = new org.springframework.web.cors.CorsConfiguration();
                    corsConfiguration.setAllowedOriginPatterns(java.util.List.of("*"));
                    corsConfiguration.setAllowedMethods(java.util.List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                    corsConfiguration.setAllowedHeaders(java.util.List.of("*"));
                    corsConfiguration.setAllowCredentials(true);
                    corsConfiguration.setMaxAge(3600L);
                    return corsConfiguration;
                }))
                
                // 配置安全头
                .headers(headers -> headers
                        .frameOptions().deny()
                        .contentTypeOptions().and()
                        .httpStrictTransportSecurity(hstsConfig -> hstsConfig
                                .maxAgeInSeconds(31536000)
                                .includeSubDomains(true))
                        .referrerPolicy(ReferrerPolicyHeaderWriter.ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN))
                
                // 配置异常处理
                .exceptionHandling(exceptions -> exceptions
                        .accessDeniedHandler(customAccessDeniedHandler))
                
                // 禁用HTTP Basic认证
                .httpBasic(httpBasic -> httpBasic.disable())
                
                // 禁用表单登录
                .formLogin(formLogin -> formLogin.disable());

        return http.build();
    }
}
