package com.hotelService.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "hm_hotel")
public class Hotel {

    @Id
    private String hotelId;

    private String name;

    private String location;

    private String about;

}
