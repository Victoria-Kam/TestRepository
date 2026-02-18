package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Hotel;
import com.example.demo.service.HotelService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RequestMapping("/property-view")
@RestController
public class HotelController {

    private final HotelService hotelService;

    @Autowired
    public HotelController(HotelService hotelService){
        this.hotelService = hotelService;
    }
    
    
    @Operation(method = "GET", description = "Outputting a list of hotels", tags = "hotels")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List output"
            )
    })
    @GetMapping("/hotels")
    public ResponseEntity<List<Hotel>> getHotels() {
        return new ResponseEntity<>(hotelService.findAll(), HttpStatus.OK);
    }



    @Operation(method = "GET", description = "Get hotel by ID", tags = "getHotel")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "404",
                    description = "hotel not found"
            ),
            @ApiResponse(
                    responseCode = "200",
                    description = "hotel is exist"
            )
    })
    @GetMapping("/hotels/{id}")
    public ResponseEntity<Hotel> getHotels(@PathVariable("id") int id) {
        
        if (hotelService.findById(id).isPresent())
            return new ResponseEntity<>(hotelService.findById(id).get(), HttpStatus.OK);
        else
            return new ResponseEntity<>(hotelService.findById(id).get(), HttpStatus.NOT_FOUND);
    }



    @Operation(method = "POST", description = "adding new hotel", tags = "addingHotel")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "hotel is added"
            )
    })
    @PostMapping("/add-hotel")
    public String postMethodName(@RequestBody Hotel newHotel) {
        hotelService.addHotel(newHotel);
        return "Добавлен новый отель!";
    }


    
    @Operation(method = "POST", description = "adding new amenities by hotel ID", tags = "addingAmenities")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "amenities is added"
            )
    })
    @PostMapping("hotels/{id}/amenities")
    public String addNewAmenities(@PathVariable("id") int hotelId, @RequestBody List<String> amenities) {
        hotelService.addNewAmenities(hotelId, amenities);
        return "Новые услуги добавлены!";
    }
}
