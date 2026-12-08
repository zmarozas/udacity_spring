package com.udacity.exercises.m21.observability;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

// TODO 7
@Aspect
@Component
public class PerformanceAspect {

    private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

    // TODO 4
    @Around("@annotation(timed)")
    public Object measureExecutionTime(ProceedingJoinPoint proceedingJoinPoint, Timed timed) throws Throwable {
        String method = proceedingJoinPoint.getSignature().toShortString();

        // TODO 5
        long startNanos = System.nanoTime();
        Object result = proceedingJoinPoint.proceed();
        long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startNanos);

        if (elapsedMillis > timed.thresholdMillis()) {
            log.warn("SLOW  {} took {} ms (threshold {} ms)", method, elapsedMillis, timed.thresholdMillis());
        }
        return result;
    }
}
