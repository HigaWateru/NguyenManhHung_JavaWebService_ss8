package demo.ss8_1.service;

import demo.ss8_1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public void stockIn(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.stockIn(sku, quantity);
        if (updated == 0) throw new RuntimeException("Không tìm thấy sản phẩm");
    }

    public void stockOut(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.stockOut(sku, quantity);
        if (updated == 0) throw new RuntimeException("Xuất kho thất bại hoặc không đủ hàng");
    }

    public String inspectInventory(String username, String role) {
        try {
            Thread.sleep(500);
        } catch (Exception e) {
        }
        return "Đã kiểm kê kho";
    }

    public void deleteProduct(Long id, String username, String role) {
        productRepository.deleteById(id);
    }
}