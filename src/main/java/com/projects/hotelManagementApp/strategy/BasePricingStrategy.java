package com.projects.hotelManagementApp.strategy;

import com.projects.hotelManagementApp.entity.Inventory;

import java.math.BigDecimal;


public class BasePricingStrategy implements PricingStrategy{


    @Override
    public BigDecimal calculatePrice(Inventory inventory) {
        return inventory.getRoom().getBasePrice();
    }
}
