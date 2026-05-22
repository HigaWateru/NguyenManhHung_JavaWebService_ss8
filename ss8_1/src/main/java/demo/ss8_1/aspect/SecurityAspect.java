package demo.ss8_1.aspect;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* demo.ss8_1.service.ProductService.deleteProduct(..)) && args(id, username, role)")
    public void checkDeletePermission(Long id, String username, String role) {
        if (!"ADMIN".equals(role)) {
            throw new SecurityException("User " + username + " không có quyền xóa sản phẩm");
        }
    }
}