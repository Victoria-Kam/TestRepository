package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Hotel;
import com.example.demo.repository.Interfaces.ICountAmenities;
import com.example.demo.repository.Interfaces.ICountBrand;
import com.example.demo.repository.Interfaces.ICountCity;
import com.example.demo.repository.Interfaces.ICountCountry;

@Repository
public interface IHotelRepository extends JpaRepository<Hotel, Integer>{

    List<Hotel> findByHotelAddress_CityIgnoreCase(String searchParam);

    Hotel findByHotelNameIgnoreCase(String searchParam);
    

    @Query(" SELECT hotel.hotelAddress.city AS city, COUNT (hotel) AS count FROM Hotel hotel  GROUP BY hotel.hotelAddress.city ")
    List<ICountCity> groupByCity();

    @Query(" SELECT hotel.brand AS brand, COUNT (hotel) AS count FROM Hotel hotel  GROUP BY hotel.brand ")
    List<ICountBrand> groupByBrand();

    @Query(" SELECT hotel.hotelAddress.country AS country, COUNT (hotel) AS count FROM Hotel hotel  GROUP BY hotel.hotelAddress.country ")
    List<ICountCountry> groupByCountry();

    @Query(" SELECT amenities.nameAmenities AS amenities, COUNT (hotel) AS count FROM Hotel hotel JOIN hotel.amenities amenities  GROUP BY amenities.nameAmenities ")
    List<ICountAmenities> groupByAmenities();
    
}
