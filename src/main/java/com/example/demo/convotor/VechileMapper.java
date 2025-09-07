package com.example.demo.convotor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Vechiledto;
import com.example.demo.entity.VehicleEntity;

@Service
public class VechileMapper {


	
	private final ModelMapper modelMapper;

	public VechileMapper() {
        this.modelMapper = new ModelMapper();
    }

	public Vechiledto convertToDto(VehicleEntity vechileentiy) {
		return modelMapper.map(vechileentiy, Vechiledto.class);
	}
	
	public VehicleEntity convertToEntiy(Vechiledto vechiledto) {
		return modelMapper.map(vechiledto, VehicleEntity.class);
	}

}
