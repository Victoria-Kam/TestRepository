package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Amenities;
import com.example.demo.service.AmenitiesService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RequestMapping("/property-view")
@RestController
public class AmenitiesController {
    
        private final AmenitiesService amenitiesService;

    @Autowired
    public AmenitiesController(AmenitiesService amenitiesService){
        this.amenitiesService = amenitiesService;
    }

    @Operation(method = "GET", description = "Outputting a list of amenities", tags = "amenities")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List output"
            )
    })

    @GetMapping("/amenities")
    public ResponseEntity<List<Amenities>> getAmenities() {
        return new ResponseEntity<>(amenitiesService.findAllAmenities(), HttpStatus.OK);
    }
}
