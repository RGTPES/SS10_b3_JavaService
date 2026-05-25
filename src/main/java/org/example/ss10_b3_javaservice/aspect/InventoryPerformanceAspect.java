package org.example.ss10_b3_javaservice.aspect;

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
public class InventoryPerformanceAspect {
    private static final long SLOW_METHOD_THRESHOLD_MS = 500L;

    @Around("execution(* org.example.ss10_b3_javaservice.service.InventoryService.*(..))")
    public Object measureInventoryServicePerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();
        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - startTime;
            log.info("Hàm {} chạy mất {} ms.", methodName, duration);
            logSlowMethodIfNeeded(methodName, duration);
            return result;
        } catch (IllegalArgumentException e) {
            long duration = System.currentTimeMillis() - startTime;
            log.warn("Loi nghiep vu tai ham {} sau {} ms: {}", methodName, duration, e.getMessage());
            logSlowMethodIfNeeded(methodName, duration);
            throw e;
        } catch (DataAccessException | LockTimeoutException e) {
            long duration = System.currentTimeMillis() - startTime;
            log.error("Loi database tai ham {} sau {} ms", methodName, duration, e);
            logSlowMethodIfNeeded(methodName, duration);
            throw e;
        } catch (Throwable e) {
            long duration = System.currentTimeMillis() - startTime;
            log.error("Loi he thong tai ham {} sau {} ms", methodName, duration, e);
            logSlowMethodIfNeeded(methodName, duration);
            throw e;
        }
    }

    private void logSlowMethodIfNeeded(String methodName, long duration) {
        if (duration > SLOW_METHOD_THRESHOLD_MS) {
            log.warn("[Performance Alert] Hàm {} quá chậm ({} ms).", methodName, duration);
        }
    }
}
