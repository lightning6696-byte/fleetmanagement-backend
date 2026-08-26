package com.example.fleetmanagement.controller;

import com.example.fleetmanagement.dto.CreateTripRequest;
import com.example.fleetmanagement.entity.Trip;
import com.example.fleetmanagement.service.TripService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
@CrossOrigin(origins = "http://localhost:5173")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    // =========================
    // LẤY TẤT CẢ CHUYẾN ĐI
    // GET /api/trips
    // =========================
    @GetMapping
    public ResponseEntity<List<Trip>> getAllTrips() {
        return ResponseEntity.ok(tripService.getAllTrips());
    }

    // =========================
    // LẤY CHUYẾN ĐI THEO ID
    // GET /api/trips/{id}
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Trip> getTripById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                tripService.getTripById(id)
        );
    }

    // =========================
    // TẠO CHUYẾN ĐI MỚI
    // POST /api/trips
    // =========================
    @PostMapping
    public ResponseEntity<Trip> createTrip(
            @Valid @RequestBody CreateTripRequest request
    ) {
        return ResponseEntity.ok(
                tripService.createTrip(request)
        );
    }

    // =========================
    // HOÀN THÀNH CHUYẾN ĐI
    // PATCH /api/trips/{id}/complete
    // =========================
    @PatchMapping("/{id}/complete")
    public ResponseEntity<Trip> completeTrip(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                tripService.completeTrip(id)
        );
    }

    // =========================
    // HỦY CHUYẾN ĐI
    // PATCH /api/trips/{id}/cancel
    // =========================
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Trip> cancelTrip(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                tripService.cancelTrip(id)
        );
    }
}