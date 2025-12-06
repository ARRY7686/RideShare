package com.aadi.uber.controller;

import com.aadi.uber.dto.CreateRideRequest;
import com.aadi.uber.model.Ride;
import com.aadi.uber.model.User;
import com.aadi.uber.repository.UserRepository;
import com.aadi.uber.service.RideService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    @Autowired
    private RideService rideService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/rides")
    public ResponseEntity<Ride> createRide(@RequestBody CreateRideRequest req, Principal principal) {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        Ride ride = rideService.createRide(req, user.getId());
        return ResponseEntity.ok(ride);
    }

    @GetMapping("/rides/my")
    public ResponseEntity<List<Ride>> getMyRides(Principal principal) {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        return ResponseEntity.ok(rideService.getUserRides(user.getId()));
    }

    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable String rideId, Principal principal) {
        User caller = userRepository.findByUsername(principal.getName()).orElseThrow();
        Ride ride = rideService.completeRide(rideId, caller.getId());
        return ResponseEntity.ok(ride);
    }
}
