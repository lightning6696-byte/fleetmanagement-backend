package com.example.fleetmanagement.service;

import com.example.fleetmanagement.dto.CreateVehicleRequest;
import com.example.fleetmanagement.dto.UpdateVehicleRequest;
import com.example.fleetmanagement.dto.UpdateVehicleStatusRequest;
import com.example.fleetmanagement.entity.Vehicle;
import com.example.fleetmanagement.enums.VehicleStatus;
import com.example.fleetmanagement.exception.ResourceNotFoundException;
import com.example.fleetmanagement.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy xe có ID " + id
                        )
                );
    }

    public Vehicle createVehicle(CreateVehicleRequest request) {

        if (vehicleRepository.existsByLicensePlateIgnoreCase(
                request.getLicensePlate().trim()
        )) {
            throw new IllegalArgumentException("Biển số xe đã tồn tại");
        }

        Vehicle vehicle = new Vehicle();

        vehicle.setLicensePlate(request.getLicensePlate().trim());
        vehicle.setBrand(request.getBrand().trim());
        vehicle.setModel(request.getModel().trim());
        vehicle.setColor(request.getColor().trim());
        vehicle.setSeatCount(request.getSeatCount());
        vehicle.setStatus(VehicleStatus.IDLE);

        return vehicleRepository.save(vehicle);
    }

    public Vehicle updateVehicle(
            Long id,
            UpdateVehicleRequest request
    ) {
        Vehicle vehicle = getVehicleById(id);

        if (!vehicle.getLicensePlate()
                .equalsIgnoreCase(request.getLicensePlate().trim())
                && vehicleRepository.existsByLicensePlateIgnoreCase(
                request.getLicensePlate().trim()
        )) {
            throw new IllegalArgumentException("Biển số xe đã tồn tại");
        }

        vehicle.setLicensePlate(request.getLicensePlate().trim());
        vehicle.setBrand(request.getBrand().trim());
        vehicle.setModel(request.getModel().trim());
        vehicle.setColor(request.getColor().trim());
        vehicle.setSeatCount(request.getSeatCount());

        return vehicleRepository.save(vehicle);
    }

    public Vehicle updateVehicleStatus(
            Long id,
            UpdateVehicleStatusRequest request
    ) {
        Vehicle vehicle = getVehicleById(id);

        if (vehicle.getStatus() == VehicleStatus.BUSY) {
            throw new IllegalStateException(
                    "Không thể thay đổi trạng thái xe đang thực hiện chuyến đi"
            );
        }

        if (request.getStatus() == VehicleStatus.BUSY) {
            throw new IllegalStateException(
                    "Không thể chuyển xe sang BUSY thủ công"
            );
        }

        vehicle.setStatus(request.getStatus());

        return vehicleRepository.save(vehicle);
    }

    public void deleteVehicle(Long id) {

        Vehicle vehicle = getVehicleById(id);

        if (vehicle.getStatus() == VehicleStatus.BUSY) {
            throw new IllegalStateException(
                    "Không thể xóa xe đang thực hiện chuyến đi"
            );
        }

        vehicleRepository.delete(vehicle);
    }
}