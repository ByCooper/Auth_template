package com.bycooper.auth.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;

@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        PreAuthorize preAuthorize = handlerMethod.getMethodAnnotation(PreAuthorize.class);

        if (preAuthorize == null) {
            return true;
        }

        String userRole = (String) request.getAttribute("userRole");
        String[] requiredRoles = preAuthorize.roles();

        if (!hasRequiredRole(userRole, requiredRoles)) {
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.getWriter().write("{\"error\": \"Access denied\"}");
            return false;
        }

        return true;
    }

    private boolean hasRequiredRole(String userRole, String[] requiredRoles) {
        return Arrays.stream(requiredRoles)
                .anyMatch(role -> role.equals(userRole));
    }
}
