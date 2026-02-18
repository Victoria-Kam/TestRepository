package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.repository.Interfaces.ICountAmenities;
import com.example.demo.repository.Interfaces.ICountBrand;
import com.example.demo.repository.Interfaces.ICountCity;
import com.example.demo.repository.Interfaces.ICountCountry;
import com.example.demo.service.HistogramService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;


@RequestMapping("/property-view")
@RestController
public class HistogramController {
    
    private final HistogramService histogramService;

    @Autowired
    public HistogramController(HistogramService histogramService){
        this.histogramService = histogramService;
    }


    @Operation(method = "GET", description = "group by city", tags = "groupByCity")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List output"
            )
    })
    @GetMapping("histogram/city")
    public ResponseEntity<List<ICountCity>> groupByCity() {
        return new ResponseEntity<>(histogramService.groupByCity(), HttpStatus.OK);
    }



    @Operation(method = "GET", description = "group by brand", tags = "groupByBrand")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List output"
            )
    })
    @GetMapping("histogram/brand")
    public ResponseEntity<List<ICountBrand>> groupByBrand() {
        return new ResponseEntity<>(histogramService.groupByBrand(), HttpStatus.OK);
    }



    @Operation(method = "GET", description = "group by country", tags = "groupByCountry")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List output"
            )
    })
    @GetMapping("histogram/country")
    public ResponseEntity<List<ICountCountry>> groupByCountry() {
        return new ResponseEntity<>(histogramService.groupByCountry(), HttpStatus.OK);
    }



    @Operation(method = "GET", description = "group by amenities", tags = "groupByAmenities")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List output"
            )
    })
    @GetMapping("histogram/amenities")
    public ResponseEntity<List<ICountAmenities>> groupByAmenities() {
        return new ResponseEntity<>(histogramService.groupByAmenities(), HttpStatus.OK);
    }
}
