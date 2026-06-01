package com.ss16.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
public class AuditLogAspect {

    /**
     * Ghi log mỗi khi phương thức getEmployees() trong EmployeeController được gọi thành công
     * Pointcut trực tiếp: execution(* com.hrm.controller.EmployeeController.getEmployees(..))
     */
    @After("execution(* com.ss16.controller.EmployeeController.getEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        // Lấy tên phương thức được gọi
        String methodName = joinPoint.getSignature().getName();

        // Lấy thông tin người dùng từ SecurityContextHolder
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = (authentication != null) ? authentication.getName() : "anonymousUser";

        // Lấy thời gian hiện tại
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        // In ra console log với định dạng yêu cầu
        System.out.printf("[AUDIT LOG] Tài khoản '%s' đã gọi hàm '%s' vào lúc %s%n",
                username, methodName, timestamp);
    }
}