package com.example.fleetmanagement.controller;

import com.example.fleetmanagement.dto.CreateDriverRequest;
import com.example.fleetmanagement.dto.UpdateDriverRequest;
import com.example.fleetmanagement.dto.UpdateDriverStatusRequest;
import com.example.fleetmanagement.entity.Driver;
import com.example.fleetmanagement.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
@CrossOrigin(origins = "http://localhost:5173")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @GetMapping
    public List<Driver> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    @GetMapping("/{id}")
    public Driver getDriverById(@PathVariable Long id) {
        return driverService.getDriverById(id);
    }

    @PostMapping
    public Driver createDriver(
            @Valid @RequestBody CreateDriverRequest request
    ) {
        return driverService.createDriver(request);
    }

    @PutMapping("/{id}")
    public Driver updateDriver(
            @PathVariable Long id,
            @Valid @RequestBody UpdateDriverRequest request
    ) {
        return driverService.updateDriver(id, request);
    }

    @PatchMapping("/{id}/status")
    public Driver updateDriverStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateDriverStatusRequest request
    ) {
        return driverService.updateDriverStatus(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriver(
            @PathVariable Long id
    ) {
        driverService.deleteDriver(id);

        return ResponseEntity.noContent().build();
    }
}