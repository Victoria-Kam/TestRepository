package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.*;
import com.example.demo.repository.IAmenitiesRepository;
import com.example.demo.repository.IHotelRepository;

import jakarta.transaction.Transactional;

@Service
public class HotelService {

     private IHotelRepository hotelRepository;
     private final IAmenitiesRepository amenitiesRepository;

    @Autowired
    public HotelService(IHotelRepository hotelRepository, IAmenitiesRepository amenitiesRepository){
        this.hotelRepository = hotelRepository;
        this.amenitiesRepository = amenitiesRepository;
    }

    
    public List<Hotel> findAll(){
        return hotelRepository.findAll();
    }
    

   
    @Transactional
    public void addHotel(Hotel newHotel){

        List<Amenities> amenities = new ArrayList<>(); // достаем из бд данные, которые уже есть в yaml файле

        if(newHotel.getAmenities() != null){
            for(Amenities item : newHotel.getAmenities()){
                Integer idAmenities = item.getIdAmenities();    // ID переданного от post запроса услуги
                Optional<Amenities> amenitiesFromRepository = amenitiesRepository.findById(idAmenities);    // проверка существования этой услуги по ID
                if(amenitiesFromRepository.isPresent()){    //это потому что Optional
                    amenities.add(amenitiesFromRepository.get());   // все хорошо и услуга есть, добавляем в список для сохранения к отелю
                }
                else throw new RuntimeException("Услуги с таким ID: " + idAmenities + " нет");
            }
            newHotel.setAmenities(amenities);   // добавляем через аннотацию @SETTER
        }

        HotelAddress address = newHotel.getHotelAddress();
        if(address != null){
            address.setHotel(newHotel);
        }

        Contacts contacts = newHotel.getHotelContacts();
        if(contacts != null){
            contacts.setHotel(newHotel);
        }
        ArrivalTime arrivalTime = newHotel.getHotelArrivalTime();
        if(arrivalTime != null){
            arrivalTime.setHotel(newHotel);
        }
        hotelRepository.save(newHotel);
    }

    
    public Optional<Hotel> findById(int idHotel){
        return hotelRepository.findById(idHotel);
    }

    
    @Transactional
    public void addNewAmenities(int idHotel, List<String> amenitiesList){
        Optional<Hotel> hotel = hotelRepository.findById(idHotel);
        if(hotel.isPresent()){
            List<Amenities> amenitiesHotel = hotel.get().getAmenities();
            for(String value: amenitiesList){
                Amenities ametiesFromRepository = amenitiesRepository.findByNameAmenitiesIgnoreCase(value);            
                if(ametiesFromRepository !=null){
                    if(!amenitiesHotel.contains(ametiesFromRepository)){
                        amenitiesHotel.add(ametiesFromRepository);
                    }
                }
            }
        }
    }

}
