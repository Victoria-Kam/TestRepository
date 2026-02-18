package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Hotel;
import com.example.demo.repository.IHotelRepository;

@Service
public class SearchService {
    
    private IHotelRepository hotelRepository;

    @Autowired
    public SearchService(IHotelRepository hotelRepository){
        this.hotelRepository = hotelRepository;
    }

    public List<Hotel> searchHotelByCity(String searchParam){
        return hotelRepository.findByHotelAddress_CityIgnoreCase(searchParam);
    }


    public Hotel searchHotelByName(String searchParam){
        return hotelRepository.findByHotelNameIgnoreCase(searchParam);
    }
}
