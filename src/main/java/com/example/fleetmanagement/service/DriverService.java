package com.example.fleetmanagement.service;

import com.example.fleetmanagement.dto.CreateDriverRequest;
import com.example.fleetmanagement.dto.UpdateDriverRequest;
import com.example.fleetmanagement.dto.UpdateDriverStatusRequest;
import com.example.fleetmanagement.entity.Driver;
import com.example.fleetmanagement.enums.DriverStatus;
import com.example.fleetmanagement.exception.ResourceNotFoundException;
import com.example.fleetmanagement.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy tài xế có ID " + id
                        )
                );
    }

    public Driver createDriver(CreateDriverRequest request) {

        if (driverRepository.existsByLicenseNumberIgnoreCase(
                request.getLicenseNumber().trim()
        )) {
            throw new IllegalArgumentException("Số GPLX đã tồn tại");
        }

        Driver driver = new Driver();

        driver.setFullName(request.getFullName().trim());
        driver.setPhone(request.getPhone().trim());
        driver.setLicenseNumber(request.getLicenseNumber().trim());
        driver.setStatus(DriverStatus.AVAILABLE);

        return driverRepository.save(driver);
    }

    public Driver updateDriver(
            Long id,
            UpdateDriverRequest request
    ) {
        Driver driver = getDriverById(id);

        if (!driver.getLicenseNumber()
                .equalsIgnoreCase(request.getLicenseNumber().trim())
                && driverRepository.existsByLicenseNumberIgnoreCase(
                request.getLicenseNumber().trim()
        )) {
            throw new IllegalArgumentException("Số GPLX đã tồn tại");
        }

        driver.setFullName(request.getFullName().trim());
        driver.setPhone(request.getPhone().trim());
        driver.setLicenseNumber(request.getLicenseNumber().trim());

        return driverRepository.save(driver);
    }

    public Driver updateDriverStatus(
            Long id,
            UpdateDriverStatusRequest request
    ) {
        Driver driver = getDriverById(id);

        if (driver.getStatus() == DriverStatus.BUSY) {
            throw new IllegalStateException(
                    "Không thể thay đổi trạng thái tài xế đang thực hiện chuyến đi"
            );
        }

        if (request.getStatus() == DriverStatus.BUSY) {
            throw new IllegalStateException(
                    "Không thể chuyển tài xế sang BUSY thủ công"
            );
        }

        driver.setStatus(request.getStatus());

        return driverRepository.save(driver);
    }

    public void deleteDriver(Long id) {

        Driver driver = getDriverById(id);

        if (driver.getStatus() == DriverStatus.BUSY) {
            throw new IllegalStateException(
                    "Không thể xóa tài xế đang thực hiện chuyến đi"
            );
        }

        driverRepository.delete(driver);
    }
}