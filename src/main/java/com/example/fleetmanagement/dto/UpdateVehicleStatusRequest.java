package com.example.fleetmanagement.dto;

import com.example.fleetmanagement.enums.VehicleStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateVehicleStatusRequest {

    @NotNull(message = "Trạng thái xe không được để trống")
    private VehicleStatus status;

    public UpdateVehicleStatusRequest() {
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public void setStatus(VehicleStatus status) {
        this.status = status;
    }
}