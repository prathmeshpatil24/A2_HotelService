package com.hotelService.dto;

import lombok.Data;

@Data
public class UserResponse {

    private String userId;
    private String userName;
    private String userEmail;
    private String about;
}
