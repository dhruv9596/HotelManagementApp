package com.projects.hotelManagementApp.service;

import com.projects.hotelManagementApp.dto.HotelPriceDto;
import com.projects.hotelManagementApp.dto.HotelSearchRequest;
import com.projects.hotelManagementApp.dto.InventoryDto;
import com.projects.hotelManagementApp.dto.UpdateInventoryRequestDto;
import com.projects.hotelManagementApp.entity.Room;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {

    void initializeRoomForAYear( Room room );

    void deleteAllInventories( Room room );

    Page<HotelPriceDto> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDto> getAllInventoryByRoom(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDto updateInventoryRequestDto);
}
