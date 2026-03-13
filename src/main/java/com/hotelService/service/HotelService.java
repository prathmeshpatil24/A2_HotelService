package com.hotelService.service;

import com.hotelService.dto.HotelRequest;
import com.hotelService.dto.HotelResponse;
import com.hotelService.entity.Hotel;
import com.hotelService.exception.BadRequestException;
import com.hotelService.exception.ResourceNotFoundException;
import com.hotelService.repository.HotelRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;

    public HotelService(HotelRepository hotelRepository, ModelMapper modelMapper) {
        this.hotelRepository = hotelRepository;
        this.modelMapper = modelMapper;
    }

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


    // Get hotel by ID
    public HotelResponse getHotelById(String hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        return modelMapper.map(hotel, HotelResponse.class);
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
