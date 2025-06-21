package com.projects.hotelManagementApp.repository;

import com.projects.hotelManagementApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
