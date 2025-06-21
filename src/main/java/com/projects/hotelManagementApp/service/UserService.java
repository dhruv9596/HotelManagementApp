package com.projects.hotelManagementApp.service;

import com.projects.hotelManagementApp.dto.ProfileUpdateRequestDto;
import com.projects.hotelManagementApp.dto.UserDto;
import com.projects.hotelManagementApp.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
