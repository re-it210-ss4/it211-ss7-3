package com.it211_ss07_03;

import org.springframework.stereotype.Service;

@Service
public class FinancialService {
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        // Đã xóa toàn bộ logic verifyOtp thủ công
        return "Rút tiền thành công";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        // Đã xóa toàn bộ logic verifyOtp thủ công
        return "Chuyển khoản thành công";
    }
}
