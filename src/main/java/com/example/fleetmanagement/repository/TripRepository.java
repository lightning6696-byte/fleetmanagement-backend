package com.example.fleetmanagement.repository;

import com.example.fleetmanagement.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository extends JpaRepository<Trip, Long> {
}