package org.example.session10_baitap03.aspect;

import jakarta.persistence.LockTimeoutException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;


@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* org.example.session10_baitap03.service.InventoryService.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();
        Object result = null;
        try {
            result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - start;
            log.info("Hàm {} chạy mất {} ms", methodName, executionTime);
            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            }
            return result;
        } catch (Throwable ex) {
            long executionTime = System.currentTimeMillis() - start;
            if (ex instanceof DataAccessException || ex instanceof LockTimeoutException) {
                log.error("Lỗi hệ thống trong hàm {}: {} (thời gian {} ms)", methodName, ex.getMessage(), executionTime, ex);
            } else {
                log.warn("Lỗi nghiệp vụ trong hàm {}: {} (thời gian {} ms)", methodName, ex.getMessage(), executionTime);
            }
            throw ex;
        }
    }
}