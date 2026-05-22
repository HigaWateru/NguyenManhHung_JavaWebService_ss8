package demo.ss8_1.repository;

import demo.ss8_1.model.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findBySku(String sku);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.sku = :sku")
    int stockIn(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Modifying
    @Transactional
    @Query("update Product p SET p.quantity = p.quantity - :quantity where p.sku = :sku and p.quantity >= :quantity")
    int stockOut(@Param("sku") String sku, @Param("quantity") Integer quantity);
}