package com.it211_ss07_03;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Giả lập hàm verifyOtp hệ thống
    private boolean verifyOtp(String otp) {
        if (otp == null || otp.trim().isEmpty()) {
            return false;
        }
        return "123456".equals(otp); // Ví dụ mã OTP đúng là 123456
    }

    @Around("@annotation(com.rkiedu.annotation.RequiresOTP)")
    public Object checkOTP(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getMethod().getName();
        String[] parameterNames = signature.getParameterNames();
        Object[] args = joinPoint.getArgs();

        String otp = null;

        // Tìm tham số tên "otp" trong danh sách tham số của hàm
        if (parameterNames != null) {
            for (int i = 0; i < parameterNames.length; i++) {
                if ("otp".equals(parameterNames[i])) {
                    if (args[i] != null) {
                        otp = args[i].toString();
                    }
                    break;
                }
            }
        }

        // Xử lý bẫy dữ liệu (OTP rỗng, null) hoặc OTP không chính xác
        if (otp == null || otp.trim().isEmpty() || !verifyOtp(otp)) {
            if ("withdraw".equals(methodName)) {
                return "Rút tiền thất bại: Sai OTP";
            } else if ("transfer".equals(methodName)) {
                return "Chuyển khoản thất bại: Sai OTP";
            }
            return "Giao dịch thất bại: Sai OTP";
        }

        // OTP hợp lệ, tiến hành thực hiện hàm gốc
        return joinPoint.proceed();
    }
}