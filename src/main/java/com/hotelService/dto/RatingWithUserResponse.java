package com.hotelService.dto;

import lombok.Data;

@Data
public class RatingWithUserResponse {

    private String ratingId;

    private UserResponse userResponse;

    private int rating;

    private String feedback;
}
