package com.example.demo.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Getter
@JsonPropertyOrder({"idHotel","hotelName","brand","description","hotelAddress","hotelContacts","hotelArrivalTime","amenities"})
@Table(name = "hotel")
public class Hotel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idHotel;

    @Column(name = "hotel_name")
    private String hotelName;

    @Column(name = "brand")
    private String brand;

    @Column(name = "description")
    private String description;

    @OneToOne(mappedBy = "hotel", cascade = CascadeType.ALL)
    @JoinColumn(name = "id_address")
    private HotelAddress hotelAddress;

    @OneToOne(mappedBy = "hotel", cascade = CascadeType.ALL)
    @JoinColumn(name = "id_contacts")
    private Contacts hotelContacts;
    
    @OneToOne(mappedBy = "hotel", cascade = CascadeType.ALL)
    @JoinColumn(name = "id_arrival_time")
    private ArrivalTime hotelArrivalTime;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "hotel_to_amenities",
        joinColumns = @JoinColumn(name = "id_hotel"),
        inverseJoinColumns = @JoinColumn(name = "id_amenities")
    )
    private List<Amenities> amenities;

    public Hotel(){};

    public void SetHotelAddress(HotelAddress hotelAddress){     // для установки адреса
        this.hotelAddress = hotelAddress;
        if(hotelAddress != null)
            hotelAddress.setHotel(this);
            
    }

    public void SetHotelContact(Contacts hotelContacts){     // для установки контактных данных
        this.hotelContacts = hotelContacts;
        if(hotelContacts != null)
            hotelContacts.setHotel(this);        
    }

    public void setArrivalTime(ArrivalTime arrivalTime){
        this.hotelArrivalTime = arrivalTime;
        if(hotelArrivalTime != null)
            hotelArrivalTime.setHotel(this);
    }

    public void setAmenities(List<Amenities> amenities){
        this.amenities = amenities;
        if (amenities != null) {
            for(Amenities item : amenities){
                if(!item.getHotels().contains(this))
                    item.getHotels().add(this);
            }
        }
    }
}
