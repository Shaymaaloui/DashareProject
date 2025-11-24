package com.example.darshare.Controllers;

import com.example.darshare.DTO.CarpoolDTO;
import com.example.darshare.Entities.Carpool;
import com.example.darshare.Services.CarpoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carpool")
@CrossOrigin(origins = "*")
public class CarpoolController {
    @Autowired
    CarpoolService carpoolService;

    @PostMapping
    public ResponseEntity<Carpool> createCarpool(@RequestBody CarpoolDTO carpoolDTO){
        Carpool carpool = carpoolService.createCarpool(carpoolDTO);
        return ResponseEntity.ok(carpool);
    }

    @GetMapping
    public ResponseEntity<List<Carpool>> getAll(){
        return ResponseEntity.ok(carpoolService.findAll());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Carpool>> getAllByUserId(@PathVariable Long userId){
        return ResponseEntity.ok(carpoolService.findAllByUserId(userId));
    }

    @GetMapping("/{carpoolId}")
    public ResponseEntity<Carpool> getById(@PathVariable Long carpoolId){
        return ResponseEntity.ok(carpoolService.getById(carpoolId));
    }

}
