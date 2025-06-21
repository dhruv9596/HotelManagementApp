package com.projects.hotelManagementApp.repository;

import com.projects.hotelManagementApp.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}
