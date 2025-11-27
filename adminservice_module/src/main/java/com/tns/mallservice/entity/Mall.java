package com.tns.mallservice.entity;

import jakarta.persistence.*;
import java.util.List;
import com.tns.AdminService.Shop;

@Entity
public class Mall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mallId;

    private String mallName;
    private String location;
    private String categories;
    
    @OneToMany(mappedBy = "mall", cascade = CascadeType.ALL)
    private List<Shop> shops;


    // Getters and Setters
    public Long getMallId() {
        return mallId;
    }

    public void setMallId(Long mallId) {
        this.mallId = mallId;
    }

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCategories() {
        return categories;
    }

    public void setCategories(String categories) {
        this.categories = categories;
    }
}