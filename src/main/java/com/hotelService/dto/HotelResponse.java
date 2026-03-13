package com.hotelService.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HotelResponse {

    private String hotelId;

    private String name;

    private String location;

    private String about;
}
