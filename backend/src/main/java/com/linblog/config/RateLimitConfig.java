package com.linblog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Configuration
public class RateLimitConfig {

    @Bean
    public OncePerRequestFilter rateLimitFilter(StringRedisTemplate redisTemplate) {
        return new OncePerRequestFilter() {
            private static final String RATE_LIMIT_PREFIX = "rate_limit:";
            private static final int MAX_REQUESTS_PER_MINUTE = 60;

            @Override
            protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
                    throws ServletException, IOException {
                
                String clientIp = getClientIp(request);
                String key = RATE_LIMIT_PREFIX + clientIp;
                
                Long currentCount = redisTemplate.opsForValue().increment(key);
                
                if (currentCount != null && currentCount == 1) {
                    redisTemplate.expire(key, 1, TimeUnit.MINUTES);
                }
                
                if (currentCount != null && currentCount > MAX_REQUESTS_PER_MINUTE) {
                    response.setStatus(429);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"code\":429,\"message\":\"请求过于频繁，请稍后再试\"}");
                    return;
                }
                
                filterChain.doFilter(request, response);
            }
            
            private String getClientIp(HttpServletRequest request) {
                String ip = request.getHeader("X-Forwarded-For");
                if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                    ip = request.getHeader("X-Real-IP");
                }
                if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                    ip = request.getRemoteAddr();
                }
                return ip;
            }
        };
    }
}