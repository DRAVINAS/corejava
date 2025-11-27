package com.tns.AdminService.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tns.AdminService.Admin;
import com.tns.AdminService.Shop;
import com.tns.AdminService.repository.AdminRepository;
import com.tns.AdminService.repository.ShopRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private ShopRepository shopRepository;

    public Admin registerAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public Admin login(String username, String password) {
        return adminRepository.findByUsernameAndPassword(username, password);
    }

    public boolean approveShop(Long shopId) {
        Shop shop = shopRepository.findById(shopId).orElse(null);
        if (shop != null && "Pending".equalsIgnoreCase(shop.getShopStatus())) {
            shop.setShopStatus("Approved");
            shopRepository.save(shop);
            return true;
        }
        return false;
    }
}