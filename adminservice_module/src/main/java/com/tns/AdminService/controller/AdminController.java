package com.tns.AdminService.controller;
import com.tns.AdminService.Shop;
import com.tns.AdminService.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.tns.AdminService.Admin;
import com.tns.AdminService.service.AdminService;


import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private ShopRepository shopRepository;

    @PostMapping("/register")
    public Admin register(@RequestBody Admin admin) {
        return adminService.registerAdmin(admin);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        Admin admin = adminService.login(credentials.get("username"), credentials.get("password"));
        return admin != null ? ResponseEntity.ok(admin)
                             : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }

    @PutMapping("/approve/{shopId}")
    public ResponseEntity<String> approveShop(@PathVariable Long shopId) {
        boolean approved = adminService.approveShop(shopId);
        return approved ? ResponseEntity.ok("Shop Approved")
                        : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Shop not found or already processed");
    }
    @PostMapping("/shop/add")
    public Shop addShop(@RequestBody Shop shop) {
        return shopRepository.save(shop);
    }
}