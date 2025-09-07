package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.VehicleEntity;


public interface VechileRepo extends CrudRepository<VehicleEntity, Long>{
	
	
	
	@Query(value = "SELECT * FROM Vehicle  WHERE user_id = :bookingId ", nativeQuery = true)
	public Optional<VehicleEntity> findByBookingId(@Param("bookingId")Long bookingId);
}
