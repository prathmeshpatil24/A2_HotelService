package com.hotelService.dto;

public class HotelRequest {

    private String name;

    private String location;

    private String about;

    public String getName() {
        return this.name;
    }

    public String getLocation() {
        return this.location;
    }

    public String getAbout() {
        return this.about;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setAbout(String about) {
        this.about = about;
    }
}
