package com.projects.hotelManagementApp.controller;

import com.projects.hotelManagementApp.dto.HotelInfoDto;
import com.projects.hotelManagementApp.dto.HotelPriceDto;
import com.projects.hotelManagementApp.dto.HotelSearchRequest;
import com.projects.hotelManagementApp.service.HotelService;
import com.projects.hotelManagementApp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelPriceDto>> searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest){
        log.info("Search Hotels : " + hotelSearchRequest);
        Page<HotelPriceDto> page = inventoryService.searchHotels( hotelSearchRequest );
        return ResponseEntity.ok(page);

    }

    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelinfo(@PathVariable Long hotelId){
        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));
    }

}
