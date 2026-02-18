package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Amenities;

@Repository
public interface IAmenitiesRepository extends JpaRepository<Amenities, Integer> {

    Amenities findByNameAmenitiesIgnoreCase(String searchParam);
}
