package com.example.fleetmanagement.dto;

import com.example.fleetmanagement.enums.DriverStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateDriverStatusRequest {

    @NotNull(message = "Trạng thái tài xế không được để trống")
    private DriverStatus status;

    public UpdateDriverStatusRequest() {
    }

    public DriverStatus getStatus() {
        return status;
    }

    public void setStatus(DriverStatus status) {
        this.status = status;
    }
}