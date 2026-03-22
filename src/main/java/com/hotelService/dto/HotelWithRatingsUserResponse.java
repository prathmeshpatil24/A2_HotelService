package com.hotelService.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class HotelWithRatingsUserResponse {

    private String hotelId;

    private String name;

    private String location;

    private String about;

    private List<RatingResponse>ratingResponse = new ArrayList<>();

    //private List<RatingWithUserResponse> ratingWithUserResponses = new ArrayList<>();
}
