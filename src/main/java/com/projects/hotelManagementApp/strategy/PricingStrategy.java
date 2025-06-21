package com.projects.hotelManagementApp.strategy;

import com.projects.hotelManagementApp.entity.Inventory;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);

}
