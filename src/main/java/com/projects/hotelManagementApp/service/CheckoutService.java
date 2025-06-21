package com.projects.hotelManagementApp.service;

import com.projects.hotelManagementApp.entity.Booking;

public interface CheckoutService {

    String getCheckoutSession(Booking booking , String successUrl , String failureUrl);


}
