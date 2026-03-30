package com.hotelService.service;

import com.hotelService.dto.*;
import com.hotelService.entity.Hotel;
import com.hotelService.exception.BadRequestException;
import com.hotelService.exception.ResourceNotFoundException;
import com.hotelService.repository.HotelRepository;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final RestTemplate restTemplate;
    private final RatingServiceClient ratingServiceClient;

    public HotelService(HotelRepository hotelRepository,
                        ModelMapper modelMapper,
                        RestTemplate restTemplate,
                        RatingServiceClient ratingServiceClient) {
        this.hotelRepository = hotelRepository;
        this.modelMapper = modelMapper;
        this.restTemplate = restTemplate;
        this.ratingServiceClient = ratingServiceClient;
    }


    private final String RATING_SERVICE_URL = "http://localhost:9093/api/ratings";
//    private final String RATING_SERVICE_URL = "http://A3_RATINGSERVICE/api/ratings";

    // Create hotel
    public HotelResponse createHotel(HotelRequest request) {

        if (request.getName() == null || request.getLocation() == null) {
            throw new BadRequestException("Hotel name and location are required");
        }

        Hotel hotel = new Hotel();
        hotel.setHotelId(UUID.randomUUID().toString());
        hotel.setName(request.getName());
        hotel.setLocation(request.getLocation());
        hotel.setAbout(request.getAbout());

        Hotel savedHotel = hotelRepository.save(hotel);

        return modelMapper.map(savedHotel, HotelResponse.class);
    }


    // Get all hotels
    public List<HotelResponse> getAllHotels() {

        List<Hotel> hotels = hotelRepository.findAll();

        if (hotels.isEmpty()) {
            throw new ResourceNotFoundException("No hotels found in the system");
        }

        return hotels.stream()
                .map(hotel -> modelMapper.map(hotel, HotelResponse.class))
                .toList();
    }


    // Get hotel by ID , core functionality of this service
    public HotelResponse getHotelById(String hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        return modelMapper.map(hotel, HotelResponse.class);
    }

    public HotelWithRatingsUserResponse getHotelWithRatingsAndUser(String hotelId){

        HotelResponse hotelResponse = getHotelById(hotelId);

//        ResponseEntity<RatingApiResponse> ratingApiResponseEntity = restTemplate.getForEntity(
//                RATING_SERVICE_URL + "/by-hotel/" + hotelId,
//                RatingApiResponse.class
//        );

        ResponseEntity<RatingApiResponse> ratingApiResponseEntity = ratingServiceClient.getRatingsByHotel(hotelId);

        List<RatingResponse> ratingResponseList = ratingApiResponseEntity.getBody().getData();

        HotelWithRatingsUserResponse response = new HotelWithRatingsUserResponse();
        response.setHotelId(hotelResponse.getHotelId());
        response.setName(hotelResponse.getName());
        response.setLocation(hotelResponse.getLocation());
        response.setAbout(hotelResponse.getAbout());
        response.setRatingResponse(ratingResponseList);

        return response;
    }


    // Update hotel
    public HotelResponse updateHotel(String hotelId, HotelRequest request) {

        Hotel existingHotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        if (request.getName() != null) {
            existingHotel.setName(request.getName());
        }

        if (request.getLocation() != null) {
            existingHotel.setLocation(request.getLocation());
        }

        if (request.getAbout() != null) {
            existingHotel.setAbout(request.getAbout());
        }

        Hotel updatedHotel = hotelRepository.save(existingHotel);

        return modelMapper.map(updatedHotel, HotelResponse.class);
    }

    // Delete hotel
    public String deleteHotel(String hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        hotelRepository.delete(hotel);

        return "Hotel deleted successfully";
    }
}
