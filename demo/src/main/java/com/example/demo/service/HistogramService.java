package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.IHotelRepository;
import com.example.demo.repository.Interfaces.ICountAmenities;
import com.example.demo.repository.Interfaces.ICountBrand;
import com.example.demo.repository.Interfaces.ICountCity;
import com.example.demo.repository.Interfaces.ICountCountry;

@Service
public class HistogramService {
    

    private IHotelRepository hotelRepository;

    @Autowired
    public HistogramService(IHotelRepository hotelRepository){
        this.hotelRepository = hotelRepository;
    }

    public List<ICountCity> groupByCity(){
        return hotelRepository.groupByCity();
        
    }

    public List<ICountBrand> groupByBrand(){
        return hotelRepository.groupByBrand();
        
    }

    public List<ICountCountry> groupByCountry(){
        return hotelRepository.groupByCountry();
        
    }

    public List<ICountAmenities> groupByAmenities(){
        return hotelRepository.groupByAmenities();
        
    }
}
