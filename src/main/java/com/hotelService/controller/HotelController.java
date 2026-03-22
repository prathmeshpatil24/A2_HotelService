package com.hotelService.controller;

import com.hotelService.dto.HotelRequest;
import com.hotelService.dto.HotelResponse;
import com.hotelService.dto.HotelWithRatingsUserResponse;
import com.hotelService.service.HotelService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    // Create Hotel
    @PostMapping("/create")
    public ResponseEntity<?> createHotel(@RequestBody HotelRequest request) {

        HotelResponse response = hotelService.createHotel(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "message", "new Hotel is created:- " + response .getHotelId(),
                        "status", HttpStatus.CREATED,
                        "timestamp", LocalDateTime.now()
                ));
    }


    // Get All Hotels
    @GetMapping("/all")
    public ResponseEntity<?> getAllHotels() {

        List<HotelResponse> hotels = hotelService.getAllHotels();

        return ResponseEntity.status(HttpStatus.OK)
                .body(
                        Map.of(
                                "data", hotels,
                                "message", "getting list of hotels",
                                "timestamp", LocalDateTime.now()

                        ));
    }


    // Get Hotel By Id
    @GetMapping("/{hotelId}")
    public ResponseEntity<?> getHotelById(@PathVariable String hotelId) {

       // HotelResponse hotel = hotelService.getHotelById(hotelId);

        HotelWithRatingsUserResponse hotelWithRatingsAndUser = hotelService.getHotelWithRatingsAndUser(hotelId);

        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of(
                        "data", hotelWithRatingsAndUser,
                        "message", "data fetched",
                        "timestamp", LocalDateTime.now(),
                        "status", HttpStatus.OK
                ));
    }


    // Update Hotel
    @PutMapping("/{hotelId}")
    public ResponseEntity<?> updateHotel(
            @PathVariable String hotelId,
            @RequestBody HotelRequest request) {

        HotelResponse updatedHotel = hotelService.updateHotel(hotelId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                                "message", "data updated for id:- " + updatedHotel.getHotelId(),
                                "timestamp", LocalDateTime.now(),
                                "status", HttpStatus.CREATED
                        ));
    }


    // Delete Hotel
    @DeleteMapping("/{hotelId}")
    public ResponseEntity<?> deleteHotel(@PathVariable String hotelId) {

        String message = hotelService.deleteHotel(hotelId);

        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of(
                        "message", message,
                        "status", HttpStatus.OK,
                        "timestamp", LocalDateTime.now()
                ));
    }
}


//APIs Created
//Method	Endpoint	Purpose
//POST	/hotels	Create hotel
//GET	/hotels	Get all hotels
//GET	/hotels/{hotelId}	Get hotel by ID
//PUT	/hotels/{hotelId}	Update hotel
//DELETE	/hotels/{hotelId}	Delete hotel