package com.risnomuffler.backend.shared;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** Perubahan data (selain GET) wajib menyertakan header X-Admin-Key. */
@Configuration
class AdminKeyConfig implements WebMvcConfigurer {
    private final String adminKey;

    AdminKeyConfig(@Value("${app.admin-key}") String adminKey) {
        this.adminKey = adminKey;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                                     Object handler) throws IOException {
                if ("GET".equals(request.getMethod())
                        || adminKey.equals(request.getHeader("X-Admin-Key"))) {
                    return true;
                }
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.setContentType("application/json");
                response.getWriter().write("{\"message\":\"Akses admin ditolak\"}");
                return false;
            }
        }).addPathPatterns("/api/**");
    }
}
