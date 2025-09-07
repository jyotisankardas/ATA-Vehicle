package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "Vehicle")
public class VehicleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "vehicle_id")
    private Long vehicleId;

    @NotBlank(message = "Vehicle number is required")
    @Size(max = 20, message = "Vehicle number must not exceed 20 characters")
    @Column(name = "vehicle_no")
    private String vehicleNo;

    @NotBlank(message = "Vehicle name is required")
    @Size(max = 50, message = "Vehicle name must not exceed 50 characters")
    @Column(name = "vehicle_name")
    private String vehicleName;

    @NotNull(message = "Seating capacity is required")
    @Min(value = 1, message = "Seating capacity must be at least 1")
    @Max(value = 100, message = "Seating capacity must not exceed 100")
   @Column(name = "seating_capacity")
    private Integer seatingCapacity;

    @NotNull(message = "Fare per km is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Fare per km must be greater than 0")
    @Column(name = "fare_per_km")
    private Double farePerKm;

    @NotBlank(message = "Vehicle type is required")
    @Size(max = 30, message = "Vehicle type must not exceed 30 characters")
    @Column(name = "vehicle_type")
    private String vehicleType;
    
    @Column(name = "user_id")
    private Long userID;

//    @OneToOne(cascade = CascadeType.PERSIST)
//    @JoinColumn(name = "vehileId") // Changed to avoid conflict with primary key
//    @Valid // Ensures nested validation for DriverEntity
//    private DriverEntity driverentiy;
//    
//    @OneToMany(cascade = CascadeType.PERSIST)
//    @JoinColumn(name = "vehileId")
//    private List<RouteEntity> allroutes;
}