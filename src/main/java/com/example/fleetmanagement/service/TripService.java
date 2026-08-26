package com.example.fleetmanagement.service;

import com.example.fleetmanagement.dto.CreateTripRequest;
import com.example.fleetmanagement.entity.Driver;
import com.example.fleetmanagement.entity.Trip;
import com.example.fleetmanagement.entity.Vehicle;
import com.example.fleetmanagement.enums.DriverStatus;
import com.example.fleetmanagement.enums.TripStatus;
import com.example.fleetmanagement.enums.VehicleStatus;
import com.example.fleetmanagement.exception.ResourceNotFoundException;
import com.example.fleetmanagement.repository.DriverRepository;
import com.example.fleetmanagement.repository.TripRepository;
import com.example.fleetmanagement.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TripService {

    private final TripRepository tripRepository;
    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;

    public TripService(
            TripRepository tripRepository,
            VehicleRepository vehicleRepository,
            DriverRepository driverRepository
    ) {
        this.tripRepository = tripRepository;
        this.vehicleRepository = vehicleRepository;
        this.driverRepository = driverRepository;
    }

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }

    public Trip getTripById(Long id) {
        return tripRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy chuyến đi có ID " + id
                        )
                );
    }

    @Transactional
    public Trip createTrip(CreateTripRequest request) {

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy xe")
                );

        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy tài xế")
                );

        if (vehicle.getStatus() != VehicleStatus.IDLE) {
            throw new IllegalStateException(
                    "Xe hiện không sẵn sàng để điều phối"
            );
        }

        if (driver.getStatus() != DriverStatus.AVAILABLE) {
            throw new IllegalStateException(
                    "Tài xế hiện không sẵn sàng để điều phối"
            );
        }

        Trip trip = new Trip();

        trip.setPickupLocation(request.getPickupLocation().trim());
        trip.setDropoffLocation(request.getDropoffLocation().trim());
        trip.setVehicle(vehicle);
        trip.setDriver(driver);
        trip.setStatus(TripStatus.CREATED);

        vehicle.setStatus(VehicleStatus.BUSY);
        driver.setStatus(DriverStatus.BUSY);

        vehicleRepository.save(vehicle);
        driverRepository.save(driver);

        return tripRepository.save(trip);
    }

    @Transactional
    public Trip completeTrip(Long id) {

        Trip trip = getTripById(id);

        if (trip.getStatus() != TripStatus.CREATED) {
            throw new IllegalStateException(
                    "Chỉ chuyến đang mở mới có thể hoàn thành"
            );
        }

        trip.setStatus(TripStatus.COMPLETED);

        releaseVehicleAndDriver(trip);

        return tripRepository.save(trip);
    }

    @Transactional
    public Trip cancelTrip(Long id) {

        Trip trip = getTripById(id);

        if (trip.getStatus() != TripStatus.CREATED) {
            throw new IllegalStateException(
                    "Chỉ chuyến đang mở mới có thể hủy"
            );
        }

        trip.setStatus(TripStatus.CANCELLED);

        releaseVehicleAndDriver(trip);

        return tripRepository.save(trip);
    }

    private void releaseVehicleAndDriver(Trip trip) {

        Vehicle vehicle = trip.getVehicle();
        Driver driver = trip.getDriver();

        vehicle.setStatus(VehicleStatus.IDLE);
        driver.setStatus(DriverStatus.AVAILABLE);

        vehicleRepository.save(vehicle);
        driverRepository.save(driver);
    }
}