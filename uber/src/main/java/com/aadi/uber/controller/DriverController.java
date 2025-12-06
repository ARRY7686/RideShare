package com.aadi.uber.controller;

import com.aadi.uber.model.Ride;
import com.aadi.uber.model.User;
import com.aadi.uber.repository.UserRepository;
import com.aadi.uber.service.RideService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/driver")
public class DriverController {

    @Autowired
    private RideService rideService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/rides/requests")
    @PreAuthorize("hasAuthority('ROLE_DRIVER')")
    public ResponseEntity<List<Ride>> viewPendingRides() {
        return ResponseEntity.ok(rideService.getPendingRides());
    }

    @PostMapping("/rides/{rideId}/accept")
    @PreAuthorize("hasAuthority('ROLE_DRIVER')")
    public ResponseEntity<Ride> acceptRide(@PathVariable String rideId, Principal principal) {
        User driver = userRepository.findByUsername(principal.getName()).orElseThrow();
        Ride ride = rideService.acceptRide(rideId, driver.getId());
        return ResponseEntity.ok(ride);
    }
}
