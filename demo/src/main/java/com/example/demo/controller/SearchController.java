package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Hotel;
import com.example.demo.service.SearchService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RequestMapping("/property-view")
@RestController
public class SearchController {
    
    private final SearchService searchService;

    @Autowired
    public SearchController(SearchService searchService){
        this.searchService = searchService;
    }

    @Operation(method = "GET", description = "search by city", tags = "searchByCity")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List output"
            )
    })
    @GetMapping("/search")
    public ResponseEntity<List<Hotel>> searchHotelByCity(@RequestParam(name = "city") String searchParam) {
        return new ResponseEntity(searchService.searchHotelByCity(searchParam), HttpStatus.OK);
    }
    

    @Operation(method = "GET", description = "search by hotel name", tags = "searchByHotelName")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "List output"
            )
    })
    @GetMapping("/search/hotel-name")
    public ResponseEntity<List<Hotel>> searchHotelByName(@RequestParam(name = "hotel_name") String searchParam) {
        return new ResponseEntity(searchService.searchHotelByName(searchParam), HttpStatus.OK);
    }
}
