package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Amenities;
import com.example.demo.repository.IAmenitiesRepository;

@Service
public class AmenitiesService {
    
    private final IAmenitiesRepository amenitiesRepository;

    @Autowired
    public AmenitiesService(IAmenitiesRepository amenitiesRepository){
        this.amenitiesRepository = amenitiesRepository;
    }

    public List<Amenities> findAllAmenities(){
        return amenitiesRepository.findAll();
    }
}
