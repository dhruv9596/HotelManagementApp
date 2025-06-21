package com.projects.hotelManagementApp.dto;

import lombok.Data;

@Data
public class SignUpRequestDto {

    private String name , email,password;
    private Long id;

}