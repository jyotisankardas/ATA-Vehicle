package com.example.demo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Vechiledto {

	@NotBlank(message = "Vehicle number is required")
    @Size(max = 20, message = "Vehicle number must not exceed 20 characters")
    private String vehicleNo;

    @NotBlank(message = "Vehicle name is required")
    @Size(max = 50, message = "Vehicle name must not exceed 50 characters")
    private String vehicleName;

    @NotNull(message = "Seating capacity is required")
    @Min(value = 1, message = "Seating capacity must be at least 1")
    @Max(value = 100, message = "Seating capacity must not exceed 100")
    private Integer seatingCapacity;

    @NotNull(message = "Fare per km is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Fare per km must be greater than 0")
    private Double farePerKm;

    @NotBlank(message = "Vehicle type is required")
    @Size(max = 30, message = "Vehicle type must not exceed 30 characters")
    private String vehicleType;
    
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