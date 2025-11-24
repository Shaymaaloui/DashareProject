package com.example.darshare.Repositories;

import com.example.darshare.Entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByRequesterUserId(Long requesterId);
    List<Appointment> findByOfferOfferId(Long offerId);
}
