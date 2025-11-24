package com.example.darshare.Services;

import com.example.darshare.Entities.Appointment;
import com.example.darshare.Repositories.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment scheduleAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public void cancelAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    public List<Appointment> findByRequesterId(Long requesterId) {
        return appointmentRepository.findByRequesterUserId(requesterId);
    }

    // Additional methods for rescheduling, etc.
}
