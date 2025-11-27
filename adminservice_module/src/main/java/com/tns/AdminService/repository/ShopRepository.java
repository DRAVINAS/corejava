package com.tns.AdminService.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tns.AdminService.Shop;

public interface ShopRepository extends JpaRepository<Shop, Long> {
    List<Shop> findByMall_MallId(Long mallId); // optional
}