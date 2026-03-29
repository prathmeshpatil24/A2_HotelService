package com.hotelService.service;

import com.hotelService.dto.RatingApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "A3-RATINGSERVICE")
public interface RatingServiceClient {


    @GetMapping("/api/ratings/by-hotel/{hotelId}")
    ResponseEntity<RatingApiResponse> getRatingsByHotel(@PathVariable String hotelId);
}
