package com.projects.hotelManagementApp.dto;

import com.projects.hotelManagementApp.entity.User;
import com.projects.hotelManagementApp.entity.enums.Gender;
import lombok.Data;

@Data
public class GuestDto {
    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private Integer age;
}
