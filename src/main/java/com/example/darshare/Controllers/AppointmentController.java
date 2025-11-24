package com.example.darshare.Controllers;

import com.example.darshare.Entities.Appointment;
import com.example.darshare.Services.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<Appointment> scheduleAppointment(@RequestBody Appointment appointment) {
        Appointment scheduledAppointment = appointmentService.scheduleAppointment(appointment);
        return ResponseEntity.ok(scheduledAppointment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/requester/{requesterId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByRequester(@PathVariable Long requesterId) {
        return ResponseEntity.ok(appointmentService.findByRequesterId(requesterId));
    }

    // Additional endpoints for rescheduling, etc.
}
