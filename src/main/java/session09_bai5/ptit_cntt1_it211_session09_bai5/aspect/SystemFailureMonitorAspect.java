package session09_bai5.ptit_cntt1_it211_session09_bai5.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;

import java.util.UUID;

@Aspect
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(value = "execution(* session09_bai5.ptit_cntt1_it211_session09_bai5.service.OrderService.*(..))", throwing = "exception")
    public void logAfterThrowException(JoinPoint joinPoint, Exception exception){
        try{
            String methodName = joinPoint.getSignature().getName();
            String requestID = UUID.randomUUID().toString();

            MDC.put("requestID", requestID);
            log.error("Ngoại lệ {} được ném ra ở phương thức: {}() <-> {}", exception, methodName, exception.getMessage());
        }finally {
            // Xóa MDC tránh leak dữ liệu giữa thread
            MDC.clear();
        }

    }
}
