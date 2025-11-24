package com.example.darshare.Services;

import com.example.darshare.DTO.CarpoolDTO;
import com.example.darshare.Entities.Carpool;
import com.example.darshare.Entities.User;
import com.example.darshare.Repositories.CarpoolRepository;
import com.example.darshare.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarpoolService {
    @Autowired
    CarpoolRepository carpoolRepository;

    @Autowired
    UserRepository userRepository;

    public Carpool createCarpool (CarpoolDTO carpoolDTO){
        Carpool carpool = new Carpool();
        carpool.setAvailableSeats(carpoolDTO.availableSeats());
        carpool.setDeparture(carpoolDTO.departure());
        carpool.setDestination(carpoolDTO.destination());
        carpool.setDescription(carpoolDTO.description());
        User user = userRepository.findById(carpoolDTO.userId()).orElse(null);
        carpool.setUser(user);
        return carpoolRepository.save(carpool);
    }
    
    public Carpool getById(Long id){
        return carpoolRepository.findById(id).orElse(null);
    }

    public List<Carpool> findAll (){
        return carpoolRepository.findAll();
    }

    public List<Carpool> findAllByUserId(Long userId){
        return carpoolRepository.findAllByUserUserId(userId);
    }
}
