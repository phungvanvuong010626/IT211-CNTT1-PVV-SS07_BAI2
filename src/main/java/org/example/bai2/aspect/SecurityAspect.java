package org.example.bai2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private String currentUserRole = "VIP"; // Giả lập user chỉ là VIP
    @Before("execution(* org.example.bai2.service.ProductService.add(..))")
    public void verifyUser(JoinPoint joinPoint) {

        if (!"ADMIN".equals(currentUserRole)) {

            // LỖI LOGIC: Chỉ in cảnh báo, không chặt đứt luồng chạy!
//            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");
            throw new RuntimeException("User không có quyền thêm dữ liệu");
        }

    }

}

//Trong AOP, `@Before` Advice là đoạn code được chạy trước phương thức gốc.
//Tuy nhiên, lệnh:
//System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !!");
//chỉ có tác dụng in thông báo ra màn hình console. Nó không làm dừng chương trình, không trả về lỗi và cũng không ngăn phương thức gốc tiếp tục thực thi.
// Vì vậy, sau khi @Before chạy xong, Spring AOP vẫn tiếp tục gọi phương thức gốc như addProduct().
//Muốn chặn phương thức gốc, trong @Before phải ném ra ngoại lệ:
//throw new RuntimeException("User không có quyền thêm dữ liệu");