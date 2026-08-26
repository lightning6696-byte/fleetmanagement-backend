package com.example.fleetmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateTripRequest {

    @NotBlank(message = "Điểm đi không được để trống")
    private String pickupLocation;

    @NotBlank(message = "Điểm đến không được để trống")
    private String dropoffLocation;

    @NotNull(message = "Xe không được để trống")
    private Long vehicleId;

    @NotNull(message = "Tài xế không được để trống")
    private Long driverId;

    public CreateTripRequest() {
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }
}