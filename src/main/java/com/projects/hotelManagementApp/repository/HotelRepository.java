package com.projects.hotelManagementApp.repository;

import com.projects.hotelManagementApp.entity.Hotel;
import com.projects.hotelManagementApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel , Long> {

    List<Hotel> findByOwner(User user);
}
