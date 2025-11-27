package com.tns.AdminService;

import jakarta.persistence.*;
import com.tns.mallservice.entity.Mall;
@Entity
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long shopId;

    private String shopName;
    private String shopStatus; // e.g., "Pending", "Approved", "Rejected"
    
    @ManyToOne
    @JoinColumn(name = "mall_id") // This creates the foreign key column
    private Mall mall;

	public Long getShopId() {
		return shopId;
	}
	public void setShopId(Long shopId) {
		this.shopId = shopId;
	}
	public String getShopName() {
		return shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}
	public String getShopStatus() {
		return shopStatus;
	}
	public void setShopStatus(String shopStatus) {
		this.shopStatus = shopStatus;
	}

    
}