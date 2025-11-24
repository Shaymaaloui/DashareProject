package com.example.darshare.Repositories;

import com.example.darshare.Entities.Carpool;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarpoolRepository extends JpaRepository<Carpool, Long> {
    List<Carpool> findAllByUserUserId(Long userId);
}
